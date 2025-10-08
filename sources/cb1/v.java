package cb1;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarPlaceHolderView;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.r7;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;

/* loaded from: classes8.dex */
public final class v {

    /* renamed from: a */
    public final AppBrandRuntime f21683a;

    /* renamed from: b */
    public h f21684b;

    /* renamed from: c */
    public i f21685c;

    /* renamed from: d */
    public h0 f21686d;

    /* renamed from: e */
    public final m0 f21687e;

    /* renamed from: f */
    public final q1 f21688f;

    /* renamed from: g */
    public final oh5.g f21689g;

    /* renamed from: h */
    public int f21690h;

    /* renamed from: i */
    public u0 f21691i;

    /* renamed from: j */
    public f f21692j;

    /* renamed from: k */
    public final m f21693k;

    /* renamed from: l */
    public p5 f21694l;

    /* renamed from: m */
    public rd1.a0 f21695m;

    public v(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f21683a = runtime;
        m0 m0Var = new m0();
        this.f21687e = m0Var;
        q1 q1Var = new q1(runtime);
        this.f21688f = q1Var;
        m0Var.a((v2) ((oh5.n) q1Var.f21648e).getValue());
        m0Var.a(new z2(runtime));
        this.f21689g = oh5.h.b(oh5.i.f319904e, new p(this));
        this.f21693k = new m(this);
    }

    public final View a(int i16) {
        return c().findViewById(i16);
    }

    public final f b() {
        k6 k6VarA;
        r11.h hVar;
        h0 h0Var = this.f21686d;
        if (h0Var == null) {
            f fVar = this.f21692j;
            if (fVar != null) {
                return fVar;
            }
            kotlin.jvm.internal.o.o("blinkHelperExport");
            throw null;
        }
        f fVar2 = this.f21692j;
        if (fVar2 == null) {
            kotlin.jvm.internal.o.o("blinkHelperExport");
            throw null;
        }
        r7 r7Var = (r7) h0Var;
        k6 k6Var = r7Var.f82679b;
        s31.a aVar = s31.b.f351673a;
        if (!aVar.b(k6Var) || (k6VarA = aVar.a(r7Var.f82679b)) == null) {
            return fVar2;
        }
        b0 b0Var = r7Var.f82678a;
        if (b0Var == null || b0Var.f21503e != k6VarA.f70493y.b()) {
            b0 b0Var2 = r7Var.f82678a;
            if (b0Var2 != null && (hVar = b0Var2.f21502d.M) != null) {
                hVar.c(b0Var2.f21504f);
            }
            r7Var.f82678a = new b0(r7Var.f82679b, k6VarA.f70493y.b());
        }
        return r7Var.f82678a;
    }

    public final h c() {
        h hVar = this.f21684b;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.o.o("capsuleBarContainerLayout");
        throw null;
    }

    public final AppBrandOptionButton d() {
        i iVar = this.f21685c;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("capsuleBarView");
            throw null;
        }
        AppBrandOptionButton optionBtn = iVar.getOptionBtn();
        kotlin.jvm.internal.o.f(optionBtn, "getOptionBtn(...)");
        return optionBtn;
    }

    public final AppBrandTranslateLayout e() {
        if (this.f21695m == null) {
            this.f21695m = new q(this);
            i iVar = this.f21685c;
            if (iVar == null) {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
            AppBrandTranslateLayout translateLayout = iVar.getTranslateLayout();
            rd1.a0 a0Var = this.f21695m;
            kotlin.jvm.internal.o.d(a0Var);
            translateLayout.setOnTranslateClick(a0Var);
        }
        i iVar2 = this.f21685c;
        if (iVar2 == null) {
            kotlin.jvm.internal.o.o("capsuleBarView");
            throw null;
        }
        AppBrandTranslateLayout translateLayout2 = iVar2.getTranslateLayout();
        kotlin.jvm.internal.o.f(translateLayout2, "getTranslateLayout(...)");
        return translateLayout2;
    }

    public final void f(p5 page, qd type) {
        kotlin.jvm.internal.o.g(page, "page");
        kotlin.jvm.internal.o.g(type, "type");
        p5 p5Var = this.f21694l;
        m mVar = this.f21693k;
        if (p5Var != null) {
            mVar.getClass();
            l lVar = (l) mVar.f21613a.get(p5Var.hashCode(), null);
            if (lVar != null) {
                lVar.r();
            }
        }
        this.f21694l = page;
        mVar.getClass();
        SparseArray sparseArray = mVar.f21613a;
        l lVar2 = (l) sparseArray.get(page.hashCode(), null);
        if (lVar2 == null) {
            lVar2 = new l(mVar.f21614b, page);
            sparseArray.put(page.hashCode(), lVar2);
        }
        lVar2.f21591h = true;
        p5 p5Var2 = lVar2.f21587d;
        nb1.k kVarQ0 = p5Var2.Q0();
        if (kVarQ0 != null && kVarQ0.c()) {
            lVar2.o();
        } else {
            lVar2.p();
        }
        nb1.k kVarQ02 = p5Var2.Q0();
        if (kVarQ02 != null) {
            kVarQ02.d(lVar2);
        }
        i iVar = lVar2.f21592i.f21685c;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("capsuleBarView");
            throw null;
        }
        iVar.addOnLayoutChangeListener(lVar2);
        AppBrandCapsuleBarPlaceHolderView capsuleView = p5Var2.H.getCapsuleView();
        ViewParent parent = capsuleView != null ? capsuleView.getParent() : null;
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.addOnLayoutChangeListener(lVar2);
        }
        p5Var2.H.addOnLayoutChangeListener(lVar2);
        lVar2.d(lVar2.f21589f);
        lVar2.f(((j2) ((oh5.n) lVar2.f21590g).getValue()).f21576d);
        lVar2.k(lVar2.f21588e);
        lVar2.q();
    }

    public final void g(int i16) {
        View childAt;
        int childCount = c().getChildCount();
        int i17 = 0;
        while (true) {
            if (i17 >= childCount) {
                childAt = null;
                break;
            }
            childAt = c().getChildAt(i17);
            if (childAt.getId() == i16) {
                break;
            } else {
                i17++;
            }
        }
        c().removeView(childAt);
    }

    public final void h(Context newBase) {
        kotlin.jvm.internal.o.g(newBase, "newBase");
        h hVarC = c();
        if (hVarC.getContext() instanceof MutableContextWrapper) {
            if (hVarC.f21548w > 0) {
                hVarC.setLayoutFrozen(!(newBase instanceof Activity));
            } else {
                hVarC.setLayoutFrozen(false);
            }
            ((MutableContextWrapper) hVarC.getContext()).setBaseContext(newBase);
        }
    }

    public final void i() {
        if (this.f21684b != null) {
            c().setVisibility(this.f21690h);
            com.tencent.mm.sdk.platformtools.m2.j("AppBrandCapsuleBarManager", "restoreCapsuleBarVisibility, savedCapsuleBarContainerLayoutVisibility=" + this.f21690h, null);
        }
    }

    public final void j() {
        if (this.f21684b != null) {
            this.f21690h = c().getVisibility();
            com.tencent.mm.sdk.platformtools.m2.j("AppBrandCapsuleBarManager", "saveCapsuleBarVisibility, savedCapsuleBarContainerLayoutVisibility=" + this.f21690h, null);
        }
    }

    public final void k() {
        i iVar = this.f21685c;
        if (iVar != null) {
            if (iVar == null) {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
            iVar.f21561u = false;
            int i16 = iVar.f21552i;
            ConstraintLayout constraintLayout = iVar.f21555o;
            if (i16 == -1) {
                constraintLayout.setBackgroundResource(R.drawable.cl);
            } else {
                constraintLayout.setBackgroundResource(R.drawable.cm);
            }
        }
    }

    public final void l() {
        i iVar = this.f21685c;
        if (iVar != null) {
            if (iVar == null) {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
            iVar.f21561u = true;
            int i16 = iVar.f21552i;
            ConstraintLayout constraintLayout = iVar.f21555o;
            if (i16 == -1) {
                constraintLayout.setBackgroundResource(R.drawable.yk);
            } else {
                constraintLayout.setBackgroundResource(R.drawable.aen);
            }
        }
    }
}
