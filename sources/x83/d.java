package x83;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes9.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f421483d;

    public d(o oVar) {
        this.f421483d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f421483d;
        w83.e eVar = oVar.f421523d;
        if (eVar != null) {
            if ((eVar != null ? eVar.getParent() : null) != null) {
                w83.e eVar2 = oVar.f421523d;
                ViewParent parent = eVar2 != null ? eVar2.getParent() : null;
                kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(oVar.f421523d);
            }
        }
    }
}
