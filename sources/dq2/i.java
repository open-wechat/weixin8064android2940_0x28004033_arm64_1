package dq2;

import android.text.TextUtils;
import com.tencent.mm.plugin.fingerprint.FingerPrintAuth;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import cq2.n0;
import eo.d0;
import vn.w0;

/* loaded from: classes10.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f215481d;

    public i(n nVar) {
        this.f215481d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean zD = n0.d();
        n nVar = this.f215481d;
        if (!zD) {
            try {
                n.b(nVar, a3.f181960a);
            } catch (Exception e16) {
                m2.n("MicroMsg.HuaweiBiometricPayManagerImpl", e16, "", new Object[0]);
                n0.e(false);
            }
        }
        if (!n0.f205341a) {
            try {
                com.tencent.mm.plugin.wxpay.g.class.getClassLoader();
                if (TextUtils.isEmpty(d0.g("teec"))) {
                    m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "can not LoadLibrary fingerprintauth.so, because can not find the libteec", null);
                    n0.f205341a = false;
                } else {
                    m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "LoadLibrary fingerprintauth.so, find the libteec so", null);
                    d0.n("fingerprintauth");
                    n0.f205341a = true;
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.HuaweiBiometricPayManagerImpl", th6, "", new Object[0]);
                n0.f205341a = false;
            }
        }
        nVar.getClass();
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "initRsaKey", null);
        if (!n0.d()) {
            m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "device is not support", null);
            return;
        }
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y() || ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().x()) {
            m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "user had not reg wxpay or is isSimpleReg", null);
            return;
        }
        try {
            String strB = n0.b();
            m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "initRsaKey userId:" + strB, null);
            String rsaKey = FingerPrintAuth.getRsaKey(n0.a(a3.f181960a), strB, w0.k());
            if (TextUtils.isEmpty(rsaKey)) {
                m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "FingerPrintAuth.getRsaKey() is null", null);
                rsaKey = FingerPrintAuth.genRsaKey(n0.a(a3.f181960a), n0.b(), w0.k());
            }
            if (TextUtils.isEmpty(rsaKey)) {
                m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "FingerPrintAuth.genRsaKey() return null", null);
            } else {
                m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "initRsaKey success!", null);
            }
        } catch (Exception | UnsatisfiedLinkError e17) {
            m2.n("MicroMsg.HuaweiBiometricPayManagerImpl", e17, "", new Object[0]);
        }
    }
}
