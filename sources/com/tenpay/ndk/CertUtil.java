package com.tenpay.ndk;

import android.content.Context;
import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public class CertUtil {
    public static final String TAG = "CertUtil";
    private static CertUtil instance;
    private String cert_dir;
    private String priv_dir;
    private String publ_dir;
    private String token_dir;
    private EventListener eventListener = null;
    private String qq_id = null;
    private String login_ip = null;
    private String svr_cert = null;
    private String cert_id = null;
    private String sig_raw_buf = null;
    private String plain_buf = null;
    private byte[] plain_buf2 = null;
    private String token = null;
    private byte[] token_buf = null;
    private int token_len = 0;
    private byte[] csr_buf = null;
    private byte[] sig_buf = null;
    private byte[] cipher_buf = null;
    private byte[] certid_buf = null;
    private String mac = null;
    private String imsi = null;
    private String iccid = null;
    private String imei = null;
    private String softid = null;
    private String deskey = null;
    private String sm4Key = null;
    private int useSM4 = 0;
    private Context mContext = null;

    public interface EventListener {
        String getUniqueID();

        void onEvent(int i16, String str);
    }

    private CertUtil() {
    }

    private void checkDir(String str) {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m()) {
            r6Var.H();
        } else {
            if (r6Var.w()) {
                return;
            }
            r6Var.l();
            r6Var.H();
        }
    }

    private boolean create_dir(String str) {
        try {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                return true;
            }
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                return z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private native byte[] decrypt(byte[] bArr, byte[] bArr2);

    private boolean del_all_files(String str) {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.w()) {
            return false;
        }
        String[] strArrB = r6Var.B();
        boolean z16 = false;
        for (int i16 = 0; i16 < strArrB.length; i16++) {
            r6 r6Var2 = str.endsWith("/") ? new r6(str + strArrB[i16]) : new r6(str + "/" + strArrB[i16]);
            if (r6Var2.x()) {
                r6Var2.l();
            } else if (r6Var2.w()) {
                del_all_files(str + "/" + strArrB[i16]);
                del_dir(str + "/" + strArrB[i16], true);
                z16 = true;
            }
        }
        return z16;
    }

    private void del_dir(String str, boolean z16) {
        try {
            del_all_files(str);
            if (z16) {
                z7 z7VarA = z7.a(str.toString());
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a()) {
                    z2VarO.f199952a.e(z2VarO.f199953b);
                }
            }
        } catch (Exception unused) {
        }
    }

    private native boolean encrypt();

    private native long expireTime();

    private native boolean genCertApplyCsr();

    private native boolean genCertApplyCsrNew(int i16);

    private native boolean genQrcode();

    private String getCertDir() {
        return this.mContext.getFilesDir().getParentFile().getAbsolutePath() + "/cert";
    }

    private native boolean getCertid();

    public static CertUtil getInstance() {
        if (instance == null) {
            synchronized (CertUtil.class) {
                instance = new CertUtil();
            }
        }
        return instance;
    }

    private native boolean getToken();

    private native int getTokenCount();

    private String hexdigest(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[32];
            int i16 = 0;
            for (int i17 = 0; i17 < 16; i17++) {
                byte b16 = bArrDigest[i17];
                int i18 = i16 + 1;
                cArr2[i16] = cArr[(b16 >>> 4) & 15];
                i16 = i18 + 1;
                cArr2[i18] = cArr[b16 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    private native boolean importCert();

    private native boolean isCertExist();

    private boolean isNotEmptyDir(String str) {
        r6 r6Var = new r6(z7.a(str));
        return r6Var.m() && r6Var.w() && r6Var.E() != null;
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.length() == 0;
    }

    private boolean isValidDir(String str) {
        r6 r6Var = new r6(z7.a(str));
        return r6Var.m() && r6Var.w();
    }

    private void onNativeEvent(int i16, String str) {
        EventListener eventListener = this.eventListener;
        if (eventListener != null) {
            eventListener.onEvent(i16, str);
        }
    }

    private void setAndCheckDir(String str) {
        String certDir = getCertDir();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(certDir);
        sb6.append("/");
        sb6.append(hexdigest(str + this.imei));
        String string = sb6.toString();
        this.cert_dir = string + "/cert";
        this.priv_dir = string + "/priv";
        this.publ_dir = string + "/publ";
        this.token_dir = string + "/auth";
        checkDir(certDir);
        checkDir(this.token_dir);
    }

    private void setDir(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(getCertDir());
        sb6.append("/");
        sb6.append(hexdigest(str + this.imei));
        String string = sb6.toString();
        this.cert_dir = string + "/cert";
        this.priv_dir = string + "/priv";
        this.publ_dir = string + "/publ";
        this.token_dir = string + "/auth";
    }

    private native boolean setToken();

    private native boolean usrSig(byte[] bArr);

    public synchronized void clearAllCert() {
        del_dir(getCertDir(), true);
    }

    public synchronized void clearCert(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(getCertDir());
        sb6.append("/");
        sb6.append(hexdigest(str + this.imei));
        del_dir(sb6.toString(), true);
    }

    public synchronized void clearToken(String str) {
        if (isNullOrEmpty(str)) {
            return;
        }
        setDir(str);
        del_dir(this.token_dir, true);
    }

    public synchronized String decrypt(String str, String str2) {
        if (!isNullOrEmpty(str) && !isNullOrEmpty(str2)) {
            setAndCheckDir(str);
            if (isNotEmptyDir(this.cert_dir) && isNotEmptyDir(this.publ_dir) && isNotEmptyDir(this.priv_dir)) {
                byte[] bArrDecode = Base64.decode(str2.getBytes(), 0);
                if (bArrDecode != null && bArrDecode.length != 0) {
                    this.cert_id = str;
                    this.cipher_buf = null;
                    byte[] bArrDecrypt = decrypt(str.getBytes(), bArrDecode);
                    if (bArrDecrypt == null) {
                        return null;
                    }
                    return Base64.encodeToString(bArrDecrypt, 0);
                }
                m2.e(TAG, "base64 decode data fail, %s", str2);
                return null;
            }
            return null;
        }
        return null;
    }

    public synchronized String encrypt(String str, String str2) {
        byte[] bArr;
        String str3 = null;
        if (!isNullOrEmpty(str) && !isNullOrEmpty(str2)) {
            setAndCheckDir(str);
            if (isNotEmptyDir(this.cert_dir) && isNotEmptyDir(this.publ_dir) && isNotEmptyDir(this.priv_dir)) {
                this.cert_id = str;
                this.plain_buf = str2;
                this.cipher_buf = null;
                if (encrypt() && (bArr = this.cipher_buf) != null) {
                    try {
                        str3 = new String(bArr, rv.f32703b);
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return str3;
            }
            return null;
        }
        return null;
    }

    public native byte[] encryptWithPubkey(byte[] bArr, byte[] bArr2, boolean z16);

    public synchronized byte[] genQrcode(String str, byte[] bArr, String str2) {
        byte[] bArr2 = null;
        if (!isNullOrEmpty(str) && !isNullOrEmpty(str2) && bArr != null && bArr.length != 0) {
            setAndCheckDir(str);
            if (isNotEmptyDir(this.cert_dir) && isNotEmptyDir(this.publ_dir) && isNotEmptyDir(this.priv_dir)) {
                this.cert_id = str;
                this.plain_buf2 = bArr;
                this.cipher_buf = null;
                this.token = str2;
                if (genQrcode()) {
                    byte[] bArr3 = this.cipher_buf;
                    if (bArr3 != null) {
                        bArr2 = bArr3;
                    }
                }
                return bArr2;
            }
            return null;
        }
        return null;
    }

    public synchronized String genUserSig(String str, byte[] bArr) {
        byte[] bArr2;
        String str2 = null;
        if (!isNullOrEmpty(str) && bArr != null && bArr.length != 0) {
            setAndCheckDir(str);
            if (isNotEmptyDir(this.cert_dir) && isNotEmptyDir(this.publ_dir) && isNotEmptyDir(this.priv_dir)) {
                this.cert_id = str;
                this.sig_buf = null;
                if (usrSig(bArr) && (bArr2 = this.sig_buf) != null) {
                    try {
                        str2 = new String(bArr2, rv.f32703b);
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return str2;
            }
            return null;
        }
        return null;
    }

    public synchronized String getCertApplyCSR(String str) {
        String str2;
        byte[] bArr;
        this.qq_id = str;
        str2 = null;
        this.csr_buf = null;
        if (genCertApplyCsr() && (bArr = this.csr_buf) != null) {
            try {
                str2 = new String(bArr, "ASCII");
            } catch (Exception unused) {
                return null;
            }
        }
        return str2;
    }

    public native int getLastError();

    public synchronized String getToken(String str) {
        byte[] bArr;
        String str2 = null;
        if (isNullOrEmpty(str)) {
            return null;
        }
        setAndCheckDir(str);
        if (!isNotEmptyDir(this.token_dir)) {
            return null;
        }
        this.cert_id = str;
        if (getTokenCount() <= 0) {
            return null;
        }
        if (getToken() && (bArr = this.token_buf) != null) {
            try {
                str2 = new String(bArr, rv.f32703b);
            } catch (Exception unused) {
                return null;
            }
        }
        return str2;
    }

    public synchronized int getTokenCount(String str) {
        if (isNullOrEmpty(str)) {
            return 0;
        }
        setDir(str);
        this.cert_id = str;
        return getTokenCount();
    }

    public synchronized boolean importCert(String str, String str2) {
        if (str2.length() <= 0) {
            return false;
        }
        try {
            this.svr_cert = new String(str2.getBytes(), "ASCII");
        } catch (Exception unused) {
        }
        clearCert(str);
        setAndCheckDir(str);
        create_dir(this.cert_dir);
        create_dir(this.priv_dir);
        create_dir(this.publ_dir);
        return importCert();
    }

    public void init(Context context, EventListener eventListener) {
        this.eventListener = eventListener;
        this.mContext = context.getApplicationContext();
        String str = z.f182616a;
        String uniqueID = eventListener.getUniqueID();
        this.deskey = uniqueID;
        this.imei = uniqueID;
    }

    public synchronized boolean isCertExist(String str) {
        if (isNullOrEmpty(str)) {
            return false;
        }
        setDir(str);
        if (!isNotEmptyDir(this.cert_dir) || !isNotEmptyDir(this.publ_dir) || !isNotEmptyDir(this.priv_dir)) {
            return false;
        }
        this.cert_id = str;
        return isCertExist();
    }

    public void setEventListener(EventListener eventListener) {
        this.eventListener = eventListener;
    }

    public synchronized boolean setTokens(String str, String str2, boolean z16, String str3) {
        if (!isNullOrEmpty(str) && !isNullOrEmpty(str2)) {
            if (z16 && (str3 == null || str3.length() != 16)) {
                return false;
            }
            setAndCheckDir(str);
            if (!isValidDir(this.cert_dir)) {
                return false;
            }
            if (!isValidDir(this.token_dir)) {
                return false;
            }
            this.useSM4 = z16 ? 1 : 0;
            this.sm4Key = str3;
            this.cert_id = str;
            this.token = str2;
            this.token_len = str2.length();
            return setToken();
        }
        return false;
    }

    public synchronized String getCertApplyCSR(String str, int i16) {
        String str2;
        byte[] bArr;
        this.qq_id = str;
        str2 = null;
        this.csr_buf = null;
        if (genCertApplyCsrNew(i16) && (bArr = this.csr_buf) != null) {
            try {
                str2 = new String(bArr, "ASCII");
            } catch (Exception unused) {
                return null;
            }
        }
        return str2;
    }

    public synchronized String genUserSig(String str, String str2) {
        byte[] bArr;
        String str3 = null;
        if (!isNullOrEmpty(str) && !isNullOrEmpty(str2)) {
            setAndCheckDir(str);
            if (isNotEmptyDir(this.cert_dir) && isNotEmptyDir(this.publ_dir) && isNotEmptyDir(this.priv_dir)) {
                if (str != null && str2 != null && str.length() > 0 && str2.length() > 0) {
                    this.cert_id = str;
                    this.sig_raw_buf = str2;
                    this.sig_buf = null;
                    if (usrSig(str2.getBytes()) && (bArr = this.sig_buf) != null) {
                        try {
                            str3 = new String(bArr, rv.f32703b);
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                    return str3;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
