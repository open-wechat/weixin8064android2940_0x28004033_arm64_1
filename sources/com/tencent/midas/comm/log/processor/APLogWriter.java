package com.tencent.midas.comm.log.processor;

import com.tencent.midas.comm.log.APLogFileInfo;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Locale;

/* loaded from: classes11.dex */
public class APLogWriter {
    private FileChannel fileChannel = null;
    private MappedByteBuffer mappedByteBuffer = null;
    private RandomAccessFile randomAccessFile = null;

    public static APLogWriter create() {
        APLogWriter aPLogWriter = new APLogWriter();
        aPLogWriter.openLogFile();
        return aPLogWriter;
    }

    private void openLogFile() {
        try {
            String str = APLogFileInfo.fileName;
            RandomAccessFile randomAccessFile = new RandomAccessFile(APLogFileInfo.fileName, "rw");
            this.randomAccessFile = randomAccessFile;
            this.fileChannel = randomAccessFile.getChannel();
        } catch (FileNotFoundException unused) {
        }
    }

    private long refreshFileChannel(long j16) throws IOException {
        long size;
        try {
            size = this.fileChannel.size();
        } catch (IOException unused) {
            APLogFileInfo.updateFileName();
            openLogFile();
            size = 0;
        }
        long j17 = APLogFileUtil.maxLogFileSizeMB * 1024 * 1024;
        long j18 = (j16 + size) - j17;
        String.format(Locale.CHINA, "size to write: %d, channel size: %d, limit: %d", Long.valueOf(j16), Long.valueOf(size), Long.valueOf(j17));
        if (j18 <= 0) {
            return size;
        }
        APLogFileInfo.updateFileName();
        openLogFile();
        return 0L;
    }

    public void close() {
        try {
            FileChannel fileChannel = this.fileChannel;
            if (fileChannel != null) {
                fileChannel.close();
            }
            RandomAccessFile randomAccessFile = this.randomAccessFile;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            MappedByteBuffer mappedByteBuffer = this.mappedByteBuffer;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.force();
                this.mappedByteBuffer.clear();
            }
        } catch (Throwable unused) {
        }
    }

    public void flush() {
        MappedByteBuffer mappedByteBuffer = this.mappedByteBuffer;
        if (mappedByteBuffer != null) {
            mappedByteBuffer.force();
        }
    }

    public void write(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            long jRefreshFileChannel = refreshFileChannel(bArr.length);
            System.currentTimeMillis();
            this.mappedByteBuffer = this.fileChannel.map(FileChannel.MapMode.READ_WRITE, jRefreshFileChannel, bArr.length + bArr2.length + bArr3.length);
            System.currentTimeMillis();
            System.currentTimeMillis();
            this.mappedByteBuffer.put(bArr2);
            this.mappedByteBuffer.put(bArr);
            this.mappedByteBuffer.put(bArr3);
            this.mappedByteBuffer.force();
            System.currentTimeMillis();
            APLogFileUtil.deleteOldFileToday(APLogFileInfo.dirName);
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "cache log to file error: <%s>%s", th6.getClass().getName(), th6.getMessage());
        }
    }
}
