package k21;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.kd;
import com.tencent.mm.plugin.appbrand.nd;
import com.tencent.mm.plugin.appbrand.page.l5;

/* loaded from: classes8.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f285800d;

    public x(e eVar) {
        this.f285800d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.lifecycle.o lifecycle;
        View rootView;
        h hVar = (h) this.f285800d;
        n nVar = hVar.f285777a;
        ViewGroup viewGroup = (ViewGroup) nVar.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(nVar);
        }
        k6 runtime = nVar.f285791d;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        l5 l5VarD0 = runtime.d0();
        View viewFindViewById = (l5VarD0 == null || (rootView = l5VarD0.getRootView()) == null) ? null : rootView.findViewById(R.id.w_);
        yc1.e eVar = viewFindViewById instanceof yc1.e ? (yc1.e) viewFindViewById : null;
        if (eVar != null) {
            ViewGroup viewGroup2 = eVar.f433706f;
            if (viewGroup2 != null) {
                eVar.removeView(viewGroup2);
            }
            eVar.f433707g = null;
        }
        runtime.f70480s = null;
        k6 k6Var = hVar.f285778b.f285772b;
        g gVar = k6Var.f79178z2;
        if (gVar != null) {
            nd ndVar = k6Var.f70487v1;
            if (ndVar != null) {
                ndVar.a(gVar.f285775e);
                nd ndVar2 = k6Var.f70487v1;
                kd kdVar = ndVar2.f81087d;
                if (kdVar == null) {
                    if (kdVar != null && (lifecycle = kdVar.getLifecycle()) != null) {
                        lifecycle.c((androidx.lifecycle.v) ((oh5.n) ndVar2.f81088e).getValue());
                    }
                    ndVar2.f81087d = null;
                    k6Var.f70487v1 = null;
                }
            }
            gVar.b();
        }
    }
}
