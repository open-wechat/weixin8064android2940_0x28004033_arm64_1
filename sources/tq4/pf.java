package tq4;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Base64;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.wxmm.v2helper;

/* loaded from: classes8.dex */
public abstract class pf {

    /* renamed from: a */
    public static boolean f366649a = true;

    /* renamed from: b */
    public static boolean f366650b = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4).getBoolean("auth_info_prefs_use_net_ml_cert", false);

    /* renamed from: c */
    public static int f366651c = 0;

    /* renamed from: d */
    public static byte[] f366652d = null;

    /* renamed from: e */
    public static byte[] f366653e = null;

    /* renamed from: f */
    public static int f366654f = 0;

    /* renamed from: g */
    public static int f366655g = 1;

    /* renamed from: h */
    public static long f366656h;

    static {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "summerauths USE_ECDH[%s] USE_ML[%s]", Boolean.valueOf(f366649a), Boolean.valueOf(f366650b));
        e();
        f366656h = 0L;
    }

    public static int a() {
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4);
        int i16 = sharedPreferences.getInt("auth_info_prefs_test_ecdh_version", 0);
        if (i16 == 1) {
            sharedPreferences.edit().remove("auth_info_prefs_test_ecdh_version").commit();
        }
        if (i16 == 1) {
            return 10010;
        }
        return f366654f;
    }

    public static byte[] b() {
        int iU = f366655g;
        try {
            iU = rg0.j1.n().f345592b.f66669d.U();
        } catch (AssertionError | Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EcdhMgr", e16.getLocalizedMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "getEcdhKey cert region " + iU + " current: " + f366655g, null);
        if (iU != f366655g) {
            f366655g = iU;
            d(iU);
        }
        return f366652d;
    }

    public static long c(byte[] bArr) {
        int i16 = f366651c;
        byte[] bArrB = b();
        int iU = f366655g;
        try {
            iU = rg0.j1.n().f345592b.f66669d.U();
        } catch (AssertionError | Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EcdhMgr", e16.getLocalizedMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "getEcdsaKey cert region " + iU + " current: " + f366655g + " " + f366654f, null);
        if (iU != f366655g) {
            f366655g = iU;
            d(iU);
        }
        long jCreateHybridEcdhCryptoEngine = UtilsJni.CreateHybridEcdhCryptoEngine(i16, bArrB, f366653e, bArr);
        Object[] objArr = new Object[4];
        objArr[0] = Long.valueOf(jCreateHybridEcdhCryptoEngine);
        objArr[1] = Integer.valueOf(bArr == null ? -1 : bArr.length);
        objArr[2] = Integer.valueOf(f366651c);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        objArr[3] = new com.tencent.mm.sdk.platformtools.c4();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "summerauths getHybridEcdhCryptoEngine engine[%s] autoauth_key[%s] nid[%s] stack[%s]", objArr);
        return jCreateHybridEcdhCryptoEngine;
    }

    public static void d(int i16) {
        if (i16 == 1) {
            e();
        } else {
            if (i16 != 2) {
                return;
            }
            f366654f = CdnLogic.kMediaTypeFavoriteBigFile;
            f366651c = v2helper.EMethodOutputVolumeScaleEnable;
            f366652d = Base64.decode("BOplP5sD+V3TlZJ3I9Kq19fvdwLRfsj/35JH45uCHI2LT1/Z52MOK5D1T3DH2HX6359Rj2yaKBj57FV106blwJQ=", 0);
            f366653e = Base64.decode("LS0tLS1CRUdJTiBQVUJMSUMgS0VZLS0tLS0KTUZrd0V3WUhLb1pJemowQ0FRWUlLb1pJemowREFRY0RRZ0FFZVlGbzdHZUxLUkZWYVBDVS82ZTZSanVQbWpSWgpaSFI1SmtIOHlCK3hzQVZzSHF3NFUzc2tHdUh6SUU2bW9HN2NlbUgxQVhjN0tVOW5VZWxnTytCaDdnPT0KLS0tLS1FTkQgUFVCTElDIEtFWS0tLS0tCg==", 0);
        }
    }

    public static void e() {
        if (f366650b) {
            f366654f = 10001;
            f366651c = v2helper.EMethodOutputVolumeScaleEnable;
            f366652d = Base64.decode("BJO0cjvgelbYHm8ZlKVVl63oMbeMYLjIqaWtZWvBBTSm7PzWslBMy8loLcnG9dITvDzD6YpddZdH1PnHxG8Kpvo=", 0);
            f366653e = Base64.decode("LS0tLS1CRUdJTiBQVUJMSUMgS0VZLS0tLS0KTUZrd0V3WUhLb1pJemowQ0FRWUlLb1pJemowREFRY0RRZ0FFQ0JvQVdmMC84ZVJEL0NKeWIxU3RKckhPeVcyVwo2Z3ZjaUh1TTZOZk82cWhLNDJKTjZSRmxucEtZbVAyTlBYbnd3L05VVFpMM05Qa3FZVEh2Q1AwSmtnPT0KLS0tLS1FTkQgUFVCTElDIEtFWS0tLS0tCg==", 0);
            return;
        }
        f366654f = 10009;
        f366651c = v2helper.EMethodOutputVolumeScaleEnable;
        f366652d = Base64.decode("BI2xbGdfzrMI1qWI8Yatcqv5Z1vFLwtLdm1DkHGEUh6ZzRqDMMVeQ4Xxy+YxgR8D/KPo6hGx5iaDKtdQs5XaeEE=", 0);
        f366653e = Base64.decode("LS0tLS1CRUdJTiBQVUJMSUMgS0VZLS0tLS0KTUZrd0V3WUhLb1pJemowQ0FRWUlLb1pJemowREFRY0RRZ0FFYmJLaC9KRGJxbnpLNWFPRzQ4cnF0YnlmQ2g5dAorMlNWZ3RsTGpUU2FwemFxUGlpY2RQUkVHSmM4L2xDaHUxU2cxa1hIcTRyNW1ieFpMcUxVVUhTODl3PT0KLS0tLS1FTkQgUFVCTElDIEtFWS0tLS0tCg==", 0);
    }

    public static void f(long j16) {
        UtilsJni.ReleaseHybridEcdhCryptoEngine(j16);
        Long lValueOf = Long.valueOf(j16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "summerauths releaseHybridEcdhCryptoEngine engine[%s] stack[%s]", lValueOf, new com.tencent.mm.sdk.platformtools.c4());
    }

    public static void g(int i16) {
        f366654f = i16;
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4);
        sharedPreferences.edit().putInt("auth_info_prefs_test_ecdh_version", 1).commit();
        sharedPreferences.getInt("auth_info_prefs_test_ecdh_version", 0);
    }

    public static synchronized boolean h() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "summerauths switchCert LAST_SWITCH_TIME[%s] old USE_ML[%s] stack[%s]", Long.valueOf(f366656h), Boolean.valueOf(f366650b), new com.tencent.mm.sdk.platformtools.c4());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = f366656h;
        if (600000 >= jElapsedRealtime - j16 && j16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "summerauths switchCert LAST_SWITCH_TIME freq limit [%s]ms ret false", Long.valueOf(jElapsedRealtime - j16));
            return false;
        }
        f366656h = SystemClock.elapsedRealtime();
        f366650b = !f366650b;
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4);
        boolean zCommit = sharedPreferences.edit().putBoolean("auth_info_prefs_use_net_ml_cert", f366650b).commit();
        sharedPreferences.getBoolean("auth_info_prefs_use_net_ml_cert", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcdhMgr", "summerauths switchCert to [%s] save sp[%s]", Boolean.valueOf(f366650b), Boolean.valueOf(zCommit));
        e();
        return zCommit;
    }
}
