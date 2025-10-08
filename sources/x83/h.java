package x83;

import android.graphics.Rect;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f421492d;

    /* renamed from: e */
    public final /* synthetic */ int f421493e;

    /* renamed from: f */
    public final /* synthetic */ boolean f421494f;

    public h(o oVar, int i16, boolean z16) {
        this.f421492d = oVar;
        this.f421493e = i16;
        this.f421494f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f421492d;
        w83.d dVar = oVar.f421522c;
        Rect rect = dVar != null ? dVar.f389835v : null;
        int i16 = this.f421493e;
        if (rect != null) {
            oVar.d(i16, this.f421494f, oVar.f421524e);
            return;
        }
        c93.d dVar2 = oVar.f421524e;
        if (dVar2 == null || dVar2 == null) {
            return;
        }
        dVar2.f(i16);
    }
}
