package cq2;

import com.tencent.mm.plugin.fingerprint.FingerPrintAuth;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class a2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c2 f205268d;

    public a2(c2 c2Var) {
        this.f205268d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strGenRsaKey;
        if (n0.c()) {
            m2.j("MicroMsg.SyncGenRsaKey", "device is support FingerPrintAuth", null);
            strGenRsaKey = FingerPrintAuth.genRsaKey(n0.a(a3.f181960a), n0.b(), vn.w0.k());
        } else {
            m2.e("MicroMsg.SyncGenRsaKey", "device is not support FingerPrintAuth", null);
            strGenRsaKey = "";
        }
        b2 b2Var = this.f205268d.f205277a;
        if (b2Var != null) {
            b2Var.a(strGenRsaKey);
        }
    }
}
