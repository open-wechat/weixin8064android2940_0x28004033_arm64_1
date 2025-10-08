package gg0;

import nu4.e;
import nu4.h;
import rd5.t0;
import rg0.j1;

/* loaded from: classes6.dex */
public class b implements nu4.b, Runnable {

    /* renamed from: d */
    public static final b f246810d = new b();

    /* renamed from: e */
    public static final nu4.c f246811e = new e(j1.t().a(0, Boolean.class), new h(j1.t().a(1, Boolean.class)));

    @Override // nu4.b
    public void a(nu4.c cVar, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((t0) t0.f344539d).A("FewShotBooster");
            return;
        }
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        t0Var.t(this, 1800000L, "FewShotBooster");
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x00c2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gg0.b.run():void");
    }
}
