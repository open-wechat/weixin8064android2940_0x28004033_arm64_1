package p43;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import hl.y0;

/* loaded from: classes3.dex */
public final class i extends n43.g implements b {

    /* renamed from: v, reason: collision with root package name */
    public y0 f324370v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l43.p apiCenter) {
        super(apiCenter, "MediaGallery.ImageBottomBarLayer");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
    }

    public static final void X(i iVar, a53.q qVar) {
        l43.k kVar;
        a53.m mVar;
        l43.r rVar = iVar.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (mVar = (a53.m) iVar.D(a53.m.class)) == null) {
            return;
        }
        mVar.E2(kVar, iVar.f308680s, qVar);
    }

    @Override // p43.b
    public void A() {
        V();
        h hVar = new h(this);
        n43.b bVar = new n43.b(this);
        hVar.invoke(bVar);
        bVar.a(this);
        S();
    }

    @Override // l43.e, l43.l
    public void B() {
        this.f295707n = true;
        K("onSelected", new Object[0]);
        V();
        S();
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_3, (ViewGroup) null);
        this.f324370v = new y0(viewInflate);
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // p43.b
    public void g() {
        V();
        g gVar = new g(this);
        n43.b bVar = new n43.b(this);
        gVar.invoke(bVar);
        bVar.a(this);
        S();
    }

    @Override // l43.l
    public void onResume() {
        V();
        S();
    }

    @Override // n43.g, l43.e, l43.l
    public void s(View parentView) throws Resources.NotFoundException, ClassNotFoundException {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        super.s(parentView);
        y0 y0Var = this.f324370v;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        FrameLayout frameLayoutA = y0Var.a();
        kotlin.jvm.internal.o.f(frameLayoutA, "getBtnMore(...)");
        n43.d.Q(this, frameLayoutA, null, 1, null);
        n43.d.O(this, frameLayoutA, null, new c(this), 1, null);
        y0 y0Var2 = this.f324370v;
        if (y0Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (y0Var2.f263057c == null) {
            y0Var2.f263057c = (FrameLayout) y0Var2.f263055a.findViewById(R.id.shw);
        }
        FrameLayout frameLayout = y0Var2.f263057c;
        kotlin.jvm.internal.o.f(frameLayout, "getBtnGrid(...)");
        n43.d.Q(this, frameLayout, null, 1, null);
        n43.d.O(this, frameLayout, null, new d(this), 1, null);
        y0 y0Var3 = this.f324370v;
        if (y0Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        FrameLayout frameLayoutB = y0Var3.b();
        kotlin.jvm.internal.o.f(frameLayoutB, "getBtnSave(...)");
        n43.d.Q(this, frameLayoutB, null, 1, null);
        n43.d.O(this, frameLayoutB, null, new e(this), 1, null);
        y0 y0Var4 = this.f324370v;
        if (y0Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        FrameLayout frameLayoutC = y0Var4.c();
        kotlin.jvm.internal.o.f(frameLayoutC, "getBtnShare(...)");
        n43.d.Q(this, frameLayoutC, null, 1, null);
        n43.d.O(this, frameLayoutC, null, new f(this), 1, null);
    }
}
