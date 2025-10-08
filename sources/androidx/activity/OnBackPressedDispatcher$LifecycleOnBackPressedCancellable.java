package androidx.activity;

import androidx.lifecycle.m;
import androidx.lifecycle.o;
import androidx.lifecycle.v;
import androidx.lifecycle.y;

/* loaded from: classes12.dex */
class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements v, a {

    /* renamed from: d */
    public final o f4876d;

    /* renamed from: e */
    public final g f4877e;

    /* renamed from: f */
    public a f4878f;

    /* renamed from: g */
    public final /* synthetic */ i f4879g;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(i iVar, o oVar, g gVar) {
        this.f4879g = iVar;
        this.f4876d = oVar;
        this.f4877e = gVar;
        oVar.a(this);
    }

    @Override // androidx.activity.a
    public void cancel() {
        this.f4876d.c(this);
        this.f4877e.removeCancellable(this);
        a aVar = this.f4878f;
        if (aVar != null) {
            aVar.cancel();
            this.f4878f = null;
        }
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) {
        if (mVar == m.ON_START) {
            this.f4878f = this.f4879g.b(this.f4877e);
            return;
        }
        if (mVar != m.ON_STOP) {
            if (mVar == m.ON_DESTROY) {
                cancel();
            }
        } else {
            a aVar = this.f4878f;
            if (aVar != null) {
                aVar.cancel();
            }
        }
    }
}
