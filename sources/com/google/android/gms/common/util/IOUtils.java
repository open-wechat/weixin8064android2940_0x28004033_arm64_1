package com.google.android.gms.common.util;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class IOUtils {

    public static final class zza extends ByteArrayOutputStream {
        private zza() {
        }

        public final void zza(byte[] bArr, int i16) {
            System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArr, i16, ((ByteArrayOutputStream) this).count);
        }
    }

    public static final class zzb {
        private final File file;

        private zzb(File file) {
            this.file = (File) Preconditions.checkNotNull(file);
        }

        public final byte[] zzdd() throws Throwable {
            FileInputStream fileInputStream;
            Throwable th6;
            try {
                fileInputStream = new FileInputStream(this.file);
            } catch (Throwable th7) {
                fileInputStream = null;
                th6 = th7;
            }
            try {
                byte[] bArrZza = IOUtils.zza(fileInputStream, fileInputStream.getChannel().size());
                IOUtils.closeQuietly(fileInputStream);
                return bArrZza;
            } catch (Throwable th8) {
                th6 = th8;
                IOUtils.closeQuietly(fileInputStream);
                throw th6;
            }
        }
    }

    private IOUtils() {
    }

    public static void close(Closeable closeable, String str, String str2) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void closeQuietly(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long copyStream(InputStream inputStream, OutputStream outputStream) {
        return copyStream(inputStream, outputStream, false);
    }

    public static boolean isGzipByteBuffer(byte[] bArr) {
        if (bArr.length > 1) {
            if ((((bArr[1] & 255) << 8) | (bArr[0] & 255)) == 35615) {
                return true;
            }
        }
        return false;
    }

    public static void lockAndTruncateFile(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (!file.exists()) {
            throw new FileNotFoundException();
        }
        FileLock fileLockLock = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable th6) {
            th = th6;
            randomAccessFile = null;
        }
        try {
            FileChannel channel = randomAccessFile.getChannel();
            fileLockLock = channel.lock();
            channel.truncate(0L);
            if (fileLockLock != null && fileLockLock.isValid()) {
                try {
                    fileLockLock.release();
                } catch (IOException unused) {
                }
            }
            closeQuietly(randomAccessFile);
        } catch (Throwable th7) {
            th = th7;
            if (fileLockLock != null && fileLockLock.isValid()) {
                try {
                    fileLockLock.release();
                } catch (IOException unused2) {
                }
            }
            if (randomAccessFile == null) {
                throw th;
            }
            closeQuietly(randomAccessFile);
            throw th;
        }
    }

    public static byte[] readInputStreamFully(InputStream inputStream) {
        return readInputStreamFully(inputStream, true);
    }

    public static byte[] toByteArray(File file) {
        return new zzb(file).zzdd();
    }

    private static long zza(InputStream inputStream, OutputStream outputStream) throws IOException {
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(outputStream);
        byte[] bArr = new byte[4096];
        long j16 = 0;
        while (true) {
            int i16 = inputStream.read(bArr);
            if (i16 == -1) {
                return j16;
            }
            outputStream.write(bArr, 0, i16);
            j16 += i16;
        }
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long copyStream(InputStream inputStream, OutputStream outputStream, boolean z16) {
        return copyStream(inputStream, outputStream, z16, 1024);
    }

    public static byte[] readInputStreamFully(InputStream inputStream, boolean z16) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copyStream(inputStream, byteArrayOutputStream, z16);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zza(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] zza(InputStream inputStream, long j16) throws IOException {
        if (j16 > 2147483647L) {
            StringBuilder sb6 = new StringBuilder(68);
            sb6.append("file is too large to fit in a byte array: ");
            sb6.append(j16);
            sb6.append(" bytes");
            throw new OutOfMemoryError(sb6.toString());
        }
        if (j16 == 0) {
            return toByteArray(inputStream);
        }
        int i16 = (int) j16;
        byte[] bArr = new byte[i16];
        int i17 = i16;
        while (i17 > 0) {
            int i18 = i16 - i17;
            int i19 = inputStream.read(bArr, i18, i17);
            if (i19 == -1) {
                return Arrays.copyOf(bArr, i18);
            }
            i17 -= i19;
        }
        int i26 = inputStream.read();
        if (i26 == -1) {
            return bArr;
        }
        zza zzaVar = new zza();
        zzaVar.write(i26);
        zza(inputStream, zzaVar);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, zzaVar.size() + i16);
        zzaVar.zza(bArrCopyOf, i16);
        return bArrCopyOf;
    }

    public static void closeQuietly(ServerSocket serverSocket) throws IOException {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long copyStream(InputStream inputStream, OutputStream outputStream, boolean z16, int i16) throws IOException {
        byte[] bArr = new byte[i16];
        long j16 = 0;
        while (true) {
            try {
                int i17 = inputStream.read(bArr, 0, i16);
                if (i17 == -1) {
                    break;
                }
                j16 += i17;
                outputStream.write(bArr, 0, i17);
            } finally {
                if (z16) {
                    closeQuietly(inputStream);
                    closeQuietly(outputStream);
                }
            }
        }
        return j16;
    }

    public static void closeQuietly(Socket socket) throws IOException {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }
}
