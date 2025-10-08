package cq2;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f205349d;

    public p0(q0 q0Var, String str) {
        this.f205349d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f205349d;
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.GenFingerPrintRsaKeyEventListener", "rsaKey is null", null);
        }
        eq2.e eVar = new eq2.e(str);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(eVar);
    }
}
