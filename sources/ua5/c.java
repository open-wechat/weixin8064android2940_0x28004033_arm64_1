package ua5;

import android.content.Context;
import androidx.lifecycle.n1;
import androidx.lifecycle.o;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.zoomimage.ZoomImageView;
import com.tencent.mm.zoomimage.subsampling.internal.m0;
import ya5.e;

/* loaded from: classes14.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoomImageView f371694d;

    public c(ZoomImageView zoomImageView) {
        this.f371694d = zoomImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVarB;
        e eVar;
        ZoomImageView zoomImageView = this.f371694d;
        if (zoomImageView.isAttachedToWindow()) {
            y yVarA = n1.a(zoomImageView);
            if (yVarA == null || (oVarB = yVarA.getLifecycle()) == null) {
                Context context = zoomImageView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                oVarB = ab5.c.b(context);
            }
            if (oVarB == null || (eVar = zoomImageView.get_subsamplingEngine()) == null) {
                return;
            }
            m0 m0Var = eVar.f433476c;
            m0Var.getClass();
            wa5.b.d();
            if (kotlin.jvm.internal.o.b(m0Var.f201634t, oVarB)) {
                return;
            }
            o oVar = m0Var.f201634t;
            v vVar = m0Var.f201628n;
            if (oVar != null) {
                oVar.c(vVar);
            }
            m0Var.f201634t = oVarB;
            if (m0Var.f201620f != null) {
                oVarB.a(vVar);
            }
        }
    }
}
