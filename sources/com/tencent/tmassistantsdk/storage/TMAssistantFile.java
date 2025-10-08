package com.tencent.tmassistantsdk.storage;

import android.os.Environment;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidParameterException;

/* loaded from: classes11.dex */
public class TMAssistantFile {
    protected static final int DataBufferMaxLen = 16384;
    protected static final String TAG = "TMAssistantFile";
    protected long mFileDataLen;
    protected String mFinalFileName;
    protected String mTempFileName;
    protected OutputStream mFileOutputStream = null;
    protected byte[] mWriteDataBuffer = null;
    protected int mDataBufferDataLen = 0;

    public TMAssistantFile(String str, String str2) {
        this.mFileDataLen = 0L;
        this.mTempFileName = str;
        this.mFinalFileName = str2;
        this.mFileDataLen = length();
        TMLog.i(TAG, "mFileDataLen = " + this.mFileDataLen);
    }

    public static String getSaveFilePath(String str) {
        String savePathRootDir;
        if (str == null || (savePathRootDir = getSavePathRootDir()) == null) {
            return null;
        }
        return savePathRootDir + "/" + str;
    }

    public static String getSavePathRootDir() {
        return a3.f181960a.getExternalCacheDir() + "/TMAssistantSDK/Download";
    }

    public static boolean isSDCardExistAndCanWrite() {
        return "mounted".equals(Environment.getExternalStorageState()) && Environment.getExternalStorageDirectory().canWrite();
    }

    private boolean moveFileFromTmpToSavaPath(String str, String str2) throws IOException {
        TMLog.i(TAG, "moveFileFromTmpToSavaPath, tmpFilePath = " + str + ", saveFilePath = " + str2);
        boolean zV = false;
        if (str != null && str2 != null) {
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.m()) {
                z7 z7VarA = z7.a(str2);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarJ = r6Var.J();
                z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (z2VarJ.a() && z2VarO.a()) {
                    try {
                        zV = z2VarO.f199952a.v(z2VarO.f199953b, z2VarJ.f199952a, z2VarJ.f199953b);
                    } catch (IOException unused) {
                    }
                }
                if (zV) {
                    GlobalUtil.updateFilePathAuthorized(str2);
                }
                return zV;
            }
        }
        TMLog.w(TAG, "moveFileFromTmpToSavaPath failed ");
        return false;
    }

    private boolean writeData(OutputStream outputStream, byte[] bArr, int i16, int i17, long j16) throws IOException {
        if (outputStream == null || bArr == null) {
            return false;
        }
        if (j16 != this.mFileDataLen) {
            TMLog.i(TAG, "writeData0 failed,filelen:" + this.mFileDataLen + ",offset:" + j16 + ",filename:" + this.mTempFileName);
            return false;
        }
        if (i17 >= 16384) {
            try {
                int i18 = this.mDataBufferDataLen;
                if (i18 > 0) {
                    outputStream.write(this.mWriteDataBuffer, 0, i18);
                    this.mDataBufferDataLen = 0;
                }
                outputStream.write(bArr, i16, i17);
                this.mFileDataLen += i17;
                return true;
            } catch (IOException e16) {
                m2.n(TAG, e16, "", new Object[0]);
                TMLog.w(TAG, "writeData1 failed " + e16.getMessage());
                return false;
            }
        }
        int i19 = this.mDataBufferDataLen;
        if (i19 + i17 > 16384 && i19 > 0) {
            try {
                outputStream.write(this.mWriteDataBuffer, 0, i19);
                this.mDataBufferDataLen = 0;
            } catch (IOException e17) {
                m2.n(TAG, e17, "", new Object[0]);
                TMLog.w(TAG, "writeData2 failed " + e17.getMessage());
                return false;
            }
        }
        System.arraycopy(bArr, i16, this.mWriteDataBuffer, this.mDataBufferDataLen, i17);
        this.mDataBufferDataLen += i17;
        this.mFileDataLen += i17;
        return true;
    }

    public synchronized void close() {
        OutputStream outputStream;
        flush();
        try {
            outputStream = this.mFileOutputStream;
        } catch (IOException e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
        if (outputStream != null) {
            outputStream.close();
            this.mFileOutputStream = null;
            this.mWriteDataBuffer = null;
            this.mFileDataLen = 0L;
        } else {
            this.mFileOutputStream = null;
            this.mWriteDataBuffer = null;
            this.mFileDataLen = 0L;
        }
    }

    public void deleteTempFile() {
        String tmpFilePath = getTmpFilePath(this.mTempFileName);
        TMLog.i(TAG, "deleteFile 1 tmpFilePathString: " + tmpFilePath);
        if (TextUtils.isEmpty(tmpFilePath)) {
            return;
        }
        r6 r6Var = new r6(tmpFilePath);
        TMLog.i(TAG, "deleteFile 2 file: " + r6Var);
        if (!r6Var.m()) {
            TMLog.i(TAG, "deleteFile 3");
            return;
        }
        TMLog.i(TAG, "deleteFile result:" + r6Var.l() + ",filename:" + tmpFilePath);
    }

    public void ensureFilePath(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            TMLog.i(TAG, "fileFullPath is null or the filename.size is zero.");
            throw new InvalidParameterException("fileFullPath is null or the filename.size is zero.");
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            boolean zT = true;
            if (str.length() != 1) {
                if (iLastIndexOf > 0) {
                    str = str.substring(0, iLastIndexOf);
                }
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
                    zT = !z2VarO2.a() ? false : z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
                if (zT) {
                    return;
                }
                TMLog.i(TAG, "Failed to create directory. dir: ".concat(str));
                throw new IOException("Failed to create directory. dir: ".concat(str));
            }
        }
        TMLog.i(TAG, "fileFullPath is not a valid full path. fileName: ".concat(str));
        throw new InvalidParameterException("fileFullPath is not a valid full path. fileName: ".concat(str));
    }

    public synchronized boolean flush() {
        int i16;
        OutputStream outputStream = this.mFileOutputStream;
        if (outputStream != null && (i16 = this.mDataBufferDataLen) > 0) {
            try {
                outputStream.write(this.mWriteDataBuffer, 0, i16);
                this.mDataBufferDataLen = 0;
                return true;
            } catch (IOException e16) {
                m2.n(TAG, e16, "", new Object[0]);
                TMLog.w(TAG, "flush failed " + e16);
            }
        }
        return false;
    }

    public String getTmpFilePath(String str) {
        String savePathRootDir;
        if (str == null || (savePathRootDir = getSavePathRootDir()) == null) {
            return null;
        }
        return savePathRootDir + "/.tmp/" + str + ".tmp";
    }

    public long length() {
        String saveFilePath = getSaveFilePath(this.mFinalFileName);
        if (saveFilePath == null) {
            return 0L;
        }
        r6 r6Var = new r6(z7.a(saveFilePath));
        if (r6Var.m()) {
            this.mFileDataLen = r6Var.z();
        } else {
            String tmpFilePath = getTmpFilePath(this.mTempFileName);
            if (tmpFilePath != null) {
                r6 r6Var2 = new r6(z7.a(tmpFilePath));
                if (r6Var2.m()) {
                    TMLog.i(TAG, tmpFilePath.concat(" exists"));
                    this.mFileDataLen = r6Var2.z();
                } else {
                    this.mFileDataLen = 0L;
                }
            }
        }
        return this.mFileDataLen;
    }

    public void moveFileToSavaPath() throws IOException {
        moveFileFromTmpToSavaPath(getTmpFilePath(this.mTempFileName), getSaveFilePath(this.mFinalFileName));
    }

    public synchronized boolean write(byte[] bArr, int i16, int i17, long j16, boolean z16) {
        if (this.mFileOutputStream == null) {
            String tmpFilePath = getTmpFilePath(this.mTempFileName);
            if (tmpFilePath == null) {
                TMLog.w(TAG, "write failed tmpFilePathString is null");
                return false;
            }
            try {
                ensureFilePath(tmpFilePath);
                this.mFileOutputStream = w6.L(tmpFilePath, true);
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
                TMLog.w(TAG, "write failed" + e16.getMessage());
                return false;
            }
        }
        if (this.mWriteDataBuffer == null) {
            this.mWriteDataBuffer = new byte[16384];
            this.mDataBufferDataLen = 0;
        }
        boolean zWriteData = writeData(this.mFileOutputStream, bArr, i16, i17, j16);
        if (!zWriteData) {
            return zWriteData;
        }
        if (!z16 || !flush()) {
            return true;
        }
        return moveFileFromTmpToSavaPath(getTmpFilePath(this.mTempFileName), getSaveFilePath(this.mFinalFileName));
    }
}
