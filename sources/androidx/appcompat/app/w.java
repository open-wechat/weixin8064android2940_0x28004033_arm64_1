package androidx.appcompat.app;

import android.view.Window;

/* loaded from: classes12.dex */
public final class w implements l0.f0 {

    /* renamed from: d */
    public final /* synthetic */ g0 f5080d;

    public w(g0 g0Var) {
        this.f5080d = g0Var;
    }

    @Override // l0.f0
    public void a(l0.r rVar, boolean z16) {
        this.f5080d.k(rVar);
    }

    @Override // l0.f0
    public boolean d(l0.r rVar) {
        Window.Callback callbackR = this.f5080d.r();
        if (callbackR == null) {
            return true;
        }
        callbackR.onMenuOpened(108, rVar);
        return true;
    }
}
