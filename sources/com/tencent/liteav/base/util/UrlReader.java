package com.tencent.liteav.base.util;

import android.net.Uri;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

@JNINamespace("liteav")
/* loaded from: classes8.dex */
public class UrlReader {
    private static final int AVSEEK_SIZE = 65536;
    private static final int SEEK_CUR = 1;
    private static final int SEEK_END = 2;
    private static final int SEEK_SET = 0;
    private static final String TAG = "UrlReader";
    private int mFileSize;
    private long mOffset;
    private InputStream mStream;
    private Uri mUri;

    public UrlReader(String str) throws FileNotFoundException {
        this.mUri = Uri.parse(str);
        open();
    }

    private void open() throws FileNotFoundException {
        try {
            InputStream inputStreamOpenInputStream = ContextUtils.getApplicationContext().getContentResolver().openInputStream(this.mUri);
            this.mStream = inputStreamOpenInputStream;
            this.mFileSize = inputStreamOpenInputStream.available();
        } catch (FileNotFoundException unused) {
            Log.e(TAG, "Fail to open uri " + this.mUri.toString(), new Object[0]);
            this.mStream = null;
        } catch (IOException e16) {
            Log.e(TAG, "Fail to get file size " + e16.getMessage(), new Object[0]);
            this.mStream = null;
        }
    }

    private long seekFromBegin(long j16) throws IOException {
        if (j16 < 0) {
            return -1L;
        }
        close();
        open();
        InputStream inputStream = this.mStream;
        if (inputStream == null) {
            return -1L;
        }
        try {
            long jSkip = inputStream.skip(j16);
            this.mOffset = jSkip;
            return jSkip;
        } catch (IOException e16) {
            Log.e(TAG, "Fail to seek " + j16 + " exception " + e16.getMessage(), new Object[0]);
            return -1L;
        }
    }

    private long seekFromCurrent(long j16) {
        if (j16 < 0) {
            return seekFromBegin(this.mOffset + j16);
        }
        try {
            long jSkip = this.mOffset + this.mStream.skip(j16);
            this.mOffset = jSkip;
            return jSkip;
        } catch (IOException e16) {
            Log.e(TAG, "Fail to seek " + j16 + " exception " + e16.getMessage(), new Object[0]);
            return -1L;
        }
    }

    private long seekFromEnd(long j16) {
        if (j16 > 0) {
            return -1L;
        }
        long j17 = this.mFileSize + j16;
        if (j17 < 0) {
            return -1L;
        }
        long j18 = this.mOffset;
        if (j17 < j18) {
            return seekFromBegin(j17);
        }
        try {
            long jSkip = j18 + this.mStream.skip(j17 - j18);
            this.mOffset = jSkip;
            return jSkip;
        } catch (IOException e16) {
            Log.e(TAG, "Fail to seek " + j16 + " exception " + e16.getMessage(), new Object[0]);
            return -1L;
        }
    }

    public void close() throws IOException {
        InputStream inputStream = this.mStream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e16) {
                Log.e(TAG, "Close exception " + e16.getMessage(), new Object[0]);
            }
        }
        this.mStream = null;
        this.mOffset = 0L;
        this.mFileSize = 0;
    }

    public int read(byte[] bArr, int i16) throws IOException {
        InputStream inputStream = this.mStream;
        int i17 = -1;
        if (inputStream == null) {
            return -1;
        }
        try {
            i17 = inputStream.read(bArr, 0, i16);
            this.mOffset += i17;
            return i17;
        } catch (IOException e16) {
            Log.e(TAG, "Read exception " + e16.getMessage(), new Object[0]);
            return i17;
        }
    }

    public long seek(long j16, int i16) {
        if (this.mStream == null) {
            return -1L;
        }
        if (i16 == 0) {
            return seekFromBegin(j16);
        }
        if (i16 == 1) {
            return seekFromCurrent(j16);
        }
        if (i16 == 2) {
            return seekFromEnd(j16);
        }
        if (i16 != 65536) {
            return -1L;
        }
        return this.mFileSize;
    }
}
