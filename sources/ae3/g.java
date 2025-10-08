package ae3;

import android.app.Activity;
import android.util.Base64;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.youtu.YTBizPalmRegister;
import com.tenpay.ndk.WxSmCryptoUtil;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import rd5.t0;
import wk5.n0;
import wq4.zs4;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a */
    public static final g f2712a = new g();

    public static /* synthetic */ void d(g gVar, Activity activity, int i16, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i17, Object obj) {
        gVar.c(activity, i16, str, (i17 & 8) != 0 ? null : str2, (i17 & 16) != 0 ? null : str3, (i17 & 32) != 0 ? null : str4, (i17 & 64) != 0 ? null : str5, (i17 & 128) != 0 ? null : str6, (i17 & 256) != 0 ? null : str7, (i17 & 512) != 0 ? null : str8);
    }

    public final void a(String str) {
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.PalmPrintHelper", "[deleteFile] error, path is empty!", null);
            return;
        }
        if (w6.k(str)) {
            w6.h(str);
            return;
        }
        m2.e("MicroMsg.PalmPrintHelper", "[deleteFile] error, file is not exits, path: " + str + '!', null);
    }

    public final byte[] b(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!(str == null || n0.K(str))) {
            if (!(bArr == null)) {
                if (!(bArr.length == 0)) {
                    byte[] bytes = str.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    byte[] bArrH = rj.k.h(bytes);
                    if (bArrH == null) {
                        m2.e("MicroMsg.PalmPrintHelper", "[doEncrypt] get encrypt key md5 fail, return", null);
                        return null;
                    }
                    try {
                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrH, "AES");
                        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                        byte[] bArrCopyOf = Arrays.copyOf(bArrH, bArrH.length);
                        kotlin.jvm.internal.o.f(bArrCopyOf, "copyOf(...)");
                        cipher.init(1, secretKeySpec, new IvParameterSpec(bArrCopyOf));
                        return cipher.doFinal(bArr);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.PalmPrintHelper", "[doEncrypt] crash happened, " + e16.getMessage(), null);
                    }
                }
            }
        }
        return null;
    }

    public final void c(Activity activity, int i16, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        ((t0) t0.f344539d).B(new e(i16, str, activity, str2, str3, str4, str5, str6, str7, str8));
    }

    public final zs4 e(be3.h hVar, String str) throws Throwable {
        byte[] bArrO;
        if (hVar == null) {
            m2.e("MicroMsg.PalmPrintHelper", "[getCdnPalmFile] error, registerResult is null", null);
            return null;
        }
        if (str == null || n0.K(str)) {
            m2.s("MicroMsg.PalmPrintHelper", "[getCdnPalmFile] warning, videoPath is isNullOrBlank", null);
            bArrO = null;
        } else {
            bArrO = w6.O(str, 0, -1);
        }
        zs4 zs4Var = new zs4();
        g gVar = f2712a;
        YTBizPalmRegister.ImageDataResult imageDataResult = hVar.f14748b;
        zs4Var.set(0, gVar.h(imageDataResult != null ? imageDataResult.data : null));
        zs4Var.set(1, gVar.h(bArrO));
        YTBizPalmRegister.ImageDataResult imageDataResult2 = hVar.f14749c;
        zs4Var.set(2, gVar.h(imageDataResult2 != null ? imageDataResult2.data : null));
        zs4Var.set(3, hVar.f14747a);
        return zs4Var;
    }

    public final String f(String str, String str2) {
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                byte[] bArrH = x8.h(str2);
                WxSmCryptoUtil wxSmCryptoUtil = WxSmCryptoUtil.getInstance();
                byte[] bytes = str.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                byte[] bArrSm2Encrypt = wxSmCryptoUtil.sm2Encrypt(bytes, bArrH);
                int lastError = WxSmCryptoUtil.getInstance().getLastError();
                if (bArrSm2Encrypt == null || lastError != 0) {
                    m2.e("MicroMsg.PalmPrintHelper", "getEncryptFileKey failed, sm2Encrypt errorCode: " + lastError, null);
                    return "";
                }
                String strEncodeToString = Base64.encodeToString(bArrSm2Encrypt, 2);
                if (!(strEncodeToString == null || strEncodeToString.length() == 0)) {
                    return strEncodeToString;
                }
                m2.e("MicroMsg.PalmPrintHelper", "getEncryptFileKey failed\uff1abase64 failed", null);
                return "";
            }
        }
        m2.e("MicroMsg.PalmPrintHelper", "getEncryptFileKey failed, sid or publicKey is null or empty!", null);
        return "";
    }

    public final String g(byte[] bArr, String str) {
        if (bArr != null) {
            boolean z16 = true;
            if (!(bArr.length == 0)) {
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    try {
                        if (w6.k(str)) {
                            w6.h(str);
                        }
                        s0.l(bArr, str);
                        m2.j("MicroMsg.PalmPrintHelper", "[saveDataToFile] path: " + str + ", fileSize: " + w6.l(str), null);
                        return str;
                    } catch (Exception e16) {
                        m2.e("MicroMsg.PalmPrintHelper", "[saveDataToFile] error, msg\uff1a" + e16.getMessage(), null);
                        return "";
                    }
                }
            }
        }
        m2.e("MicroMsg.PalmPrintHelper", "[saveDataToFile] error, data or path is empty!", null);
        return "";
    }

    public final com.tencent.mm.protobuf.g h(byte[] bArr) {
        if (bArr == null) {
            com.tencent.mm.protobuf.g DEFAULT_INSTANCE = com.tencent.mm.protobuf.g.f181695b;
            kotlin.jvm.internal.o.f(DEFAULT_INSTANCE, "DEFAULT_INSTANCE");
            return DEFAULT_INSTANCE;
        }
        if (!(bArr.length == 0)) {
            return com.tencent.mm.protobuf.g.b(bArr);
        }
        com.tencent.mm.protobuf.g DEFAULT_INSTANCE2 = com.tencent.mm.protobuf.g.f181695b;
        kotlin.jvm.internal.o.f(DEFAULT_INSTANCE2, "DEFAULT_INSTANCE");
        return DEFAULT_INSTANCE2;
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(android.app.Activity r18, int r19, java.lang.String r20, be3.h r21, be3.g r22) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ae3.g.i(android.app.Activity, int, java.lang.String, be3.h, be3.g):void");
    }
}
