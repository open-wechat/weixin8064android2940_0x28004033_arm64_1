package com.tencent.midas.comm.log.internal;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.comm.log.APLogFileInfo;
import com.tencent.midas.comm.log.processor.APLogCompressor;
import com.tencent.midas.comm.log.processor.APLogEncryptor;
import com.tencent.midas.comm.log.processor.APLogWriter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Locale;

/* loaded from: classes11.dex */
public class APLogAppender {
    private static final int AUTO_FLUSH_INTERVAL = 15000;
    private static final int BUFFER_BLOCK_SIZE = 153600;
    private static final int POSITION_INIT = 12;
    private static APLogAppender instance;
    private static boolean stopAutoFlush;
    private Handler autoFlushHandler;
    private HandlerThread autoFlushThread;
    private APLogCompressor mCompressor = null;
    private APLogEncryptor mEncryptor = null;
    private APLogWriter mWriter = null;
    private RandomAccessFile randomAccessFile = null;
    private FileChannel fileChannel = null;
    private MappedByteBuffer mappedByteBuffer = null;
    private Runnable autoFlushRunnable = new Runnable() { // from class: com.tencent.midas.comm.log.internal.APLogAppender.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                APLogAppender.this.flushAndWrite();
                if (APLogAppender.stopAutoFlush || APLogAppender.this.autoFlushHandler == null) {
                    return;
                }
                APLogAppender.this.autoFlushHandler.postDelayed(APLogAppender.this.autoFlushRunnable, 15000L);
            } catch (Throwable th6) {
                th6.getMessage();
            }
        }
    };
    private volatile long seq = 12;
    private final byte[] _bytes = new byte[0];
    private final String SPACE = " ";
    private byte[] EMPTY_BUFFER = new byte[BUFFER_BLOCK_SIZE];
    private String FLAG_BEGIN = "============mmap cache begin===========\r\n";
    private String FLAG_END = "============mmap cache end=============\r\n";

    private APLogAppender() {
        this.autoFlushThread = null;
        this.autoFlushHandler = null;
        HandlerThread handlerThread = new HandlerThread("LOG-FLUSH");
        this.autoFlushThread = handlerThread;
        handlerThread.start();
        this.autoFlushHandler = new Handler(this.autoFlushThread.getLooper());
    }

    private synchronized void checkAndFlushBuffer() {
        MappedByteBuffer mappedByteBuffer;
        try {
            mappedByteBuffer = this.mappedByteBuffer;
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "check and flush buffer error: <%s>%s", th6.getClass().getName(), th6.getMessage());
        }
        if (mappedByteBuffer == null) {
            return;
        }
        int i16 = (int) mappedByteBuffer.getLong(0);
        if (i16 <= 12) {
            this.seq = 12L;
        } else {
            flushBuffer(i16 - 12);
        }
    }

    private void createBufferProcessor() {
        if (APLog.getLogInfo() != null && APLog.getLogInfo().isCompressLog()) {
            this.mCompressor = APLogCompressor.create();
        }
        if (APLog.getLogInfo() != null && APLog.getLogInfo().isEncryptLog()) {
            this.mEncryptor = APLogEncryptor.create();
        }
        this.mWriter = APLogWriter.create();
    }

    private void flushBuffer(int i16) {
        MappedByteBuffer mappedByteBuffer = this.mappedByteBuffer;
        if (mappedByteBuffer == null) {
            return;
        }
        if (i16 > BUFFER_BLOCK_SIZE) {
            i16 = BUFFER_BLOCK_SIZE;
        }
        byte[] bArr = new byte[i16];
        mappedByteBuffer.position(12);
        this.mappedByteBuffer.get(bArr);
        this.mWriter.write(bArr, process(this.FLAG_BEGIN), process(this.FLAG_END));
        this.mappedByteBuffer.position(12);
        this.mappedByteBuffer.put(this.EMPTY_BUFFER, 12, i16);
        this.mappedByteBuffer.putLong(0, 0L);
        resetPosAndSeq();
    }

    private void initMmap() {
        if (this.mappedByteBuffer == null) {
            return;
        }
        checkAndFlushBuffer();
        this.mappedByteBuffer.putLong(0, 12L);
        this.mappedByteBuffer.putInt(8, 45);
        resetPosAndSeq();
    }

    public static APLogAppender open() {
        APLogAppender aPLogAppender = instance;
        if (aPLogAppender != null) {
            return aPLogAppender;
        }
        APLogAppender aPLogAppender2 = new APLogAppender();
        instance = aPLogAppender2;
        aPLogAppender2.createBufferProcessor();
        instance.openMmapFile();
        instance.initMmap();
        instance.startAutoFlush();
        return instance;
    }

    private void openMmapFile() {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(APLogFileInfo.mmapName, "rw");
            this.randomAccessFile = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.fileChannel = channel;
            this.mappedByteBuffer = channel.map(FileChannel.MapMode.READ_WRITE, 0L, 153600L);
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "open log mmap file error: <%s>%s", th6.getClass().getName(), th6.getMessage());
        }
    }

    private synchronized byte[] process(String str) {
        byte[] bytes;
        try {
            bytes = (System.currentTimeMillis() + " " + str).getBytes();
            APLogCompressor aPLogCompressor = this.mCompressor;
            if (aPLogCompressor != null) {
                bytes = aPLogCompressor.compress(bytes);
            }
            APLogEncryptor aPLogEncryptor = this.mEncryptor;
            if (aPLogEncryptor != null) {
                bytes = aPLogEncryptor.encrypt(bytes);
            }
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "process log error: <%s>%s", th6.getClass().getName(), th6.getMessage());
            return this._bytes;
        }
        return bytes;
    }

    private void resetPosAndSeq() {
        if (this.mappedByteBuffer == null) {
            return;
        }
        this.seq = 12L;
        this.mappedByteBuffer.position(12);
    }

    private void startAutoFlush() {
        if (APLog.getLogInfo() == null || !APLog.getLogInfo().isAutoFlush()) {
            return;
        }
        try {
            this.autoFlushHandler.postDelayed(this.autoFlushRunnable, 15000L);
        } catch (Throwable th6) {
            th6.getMessage();
        }
    }

    private void stopAutoFlush() {
        stopAutoFlush = true;
    }

    public void append(String str) {
        try {
            updateMmap(process(str));
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "append log error: <%s> %s", th6.getClass().getName(), th6.getMessage());
        }
    }

    public void flushAndWrite() {
        try {
            checkAndFlushBuffer();
            APLogWriter aPLogWriter = this.mWriter;
            if (aPLogWriter != null) {
                aPLogWriter.flush();
            }
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "flush buffer and write error: <%s>%s", th6.getClass().getName(), th6.getMessage());
        }
    }

    public synchronized void updateMmap(byte[] bArr) {
        if (this.seq + bArr.length > 102400) {
            checkAndFlushBuffer();
        }
        MappedByteBuffer mappedByteBuffer = this.mappedByteBuffer;
        if (mappedByteBuffer == null) {
            return;
        }
        mappedByteBuffer.put(bArr);
        this.seq += bArr.length;
        this.mappedByteBuffer.putLong(0, this.seq);
    }
}
