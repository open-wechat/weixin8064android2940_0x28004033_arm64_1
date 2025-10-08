package b92;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.q2;
import wq4.th1;

/* loaded from: classes14.dex */
public final class k0 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final p82.e f13302d;

    /* renamed from: e, reason: collision with root package name */
    public final wa2.m0 f13303e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13304f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f13305g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f13306h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f13307i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f13308m;

    /* renamed from: n, reason: collision with root package name */
    public a f13309n;

    /* renamed from: o, reason: collision with root package name */
    public q2 f13310o;

    /* renamed from: p, reason: collision with root package name */
    public q2 f13311p;

    /* renamed from: q, reason: collision with root package name */
    public q2 f13312q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, p82.e contentService, wa2.m0 pluginAbility) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contentService, "contentService");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f13302d = contentService;
        this.f13303e = pluginAbility;
        this.f13304f = "KTVSingContentWidget_" + hashCode();
        this.f13305g = oh5.h.a(new h0(context, this));
        this.f13306h = oh5.h.a(new i0(context, this));
        this.f13307i = oh5.h.a(new f0(context, this));
        this.f13308m = oh5.h.a(new g0(context, this));
        setOrientation(1);
        setClipChildren(false);
        g();
    }

    public static final void a(k0 k0Var, ae2.m mVar) {
        n0 n0VarF = k0Var.f13302d.f();
        if (n0VarF != null) {
            if (!(k0Var.getSingingWidget().f13235g.indexOfChild(n0VarF) != -1)) {
                ViewGroup viewGroup = k0Var.getSingingWidget().f13235g;
                viewGroup.removeAllViews();
                viewGroup.addView(n0VarF, new ViewGroup.LayoutParams(-1, viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.agv)));
            }
            th1 th1Var = mVar.f2661b;
            if (th1Var != null) {
                n0VarF.a(mVar.f2660a, th1Var);
            }
        }
    }

    public static final void f(k0 k0Var, a aVar, ae2.a0 a0Var) {
        if (kotlin.jvm.internal.o.b(k0Var.f13309n, aVar)) {
            aVar.c(a0Var);
            return;
        }
        a aVar2 = k0Var.f13309n;
        if (aVar2 != null) {
            aVar2.e(a0Var);
        }
        k0Var.f13309n = aVar;
        k0Var.removeAllViews();
        View view = aVar.f13216b;
        kotlin.jvm.internal.o.d(view);
        k0Var.addView(view, new LinearLayout.LayoutParams(-1, is4.a.b(k0Var.getContext(), CdnLogic.kAppTypeTingImage)));
        aVar.c(a0Var);
        kotlinx.coroutines.l.d(k0Var.f13302d.a(), null, null, new j0(k0Var, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d getFinishSingingWidget() {
        return (d) ((oh5.n) this.f13307i).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h1 getNoSingerWidget() {
        return (h1) ((oh5.n) this.f13308m).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l1 getPrepareSingWidget() {
        return (l1) ((oh5.n) this.f13305g).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c1 getSingingWidget() {
        return (c1) ((oh5.n) this.f13306h).getValue();
    }

    public final void g() {
        StringBuilder sb6 = new StringBuilder("collectSingState isActive: ");
        q2 q2Var = this.f13310o;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        m2.j(this.f13304f, sb6.toString(), null);
        q2 q2Var2 = this.f13310o;
        boolean z16 = q2Var2 != null && q2Var2.a();
        p82.e eVar = this.f13302d;
        if (!z16) {
            this.f13310o = kotlinx.coroutines.l.d(eVar.a(), null, null, new e0(this, null), 3, null);
        }
        q2 q2Var3 = this.f13311p;
        if (!(q2Var3 != null && q2Var3.a())) {
            this.f13311p = kotlinx.coroutines.l.d(eVar.a(), null, null, new c0(this, null), 3, null);
        }
        q2 q2Var4 = this.f13312q;
        if (q2Var4 != null && q2Var4.a()) {
            return;
        }
        this.f13312q = kotlinx.coroutines.l.d(eVar.a(), null, null, new a0(this, null), 3, null);
    }

    public final wa2.m0 getPluginAbility() {
        return this.f13303e;
    }

    public final void h() {
        if (kotlin.jvm.internal.o.b(this.f13309n, getSingingWidget())) {
            this.f13302d.f().c();
        }
    }
}
