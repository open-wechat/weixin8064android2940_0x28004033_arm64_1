package i83;

import android.content.Context;
import android.widget.FrameLayout;
import gk.v;
import ki3.r2;
import kotlin.jvm.internal.o;
import m83.k;
import oh5.n;
import qq4.q;
import s65.u2;
import ui3.z;
import vj.k6;
import vj.n9;
import vj.p9;
import vj.q9;
import vj.s;

/* loaded from: classes13.dex */
public final class g implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f268302d;

    /* renamed from: e, reason: collision with root package name */
    public final z f268303e;

    /* renamed from: f, reason: collision with root package name */
    public final k f268304f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f268305g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f268306h;

    /* renamed from: i, reason: collision with root package name */
    public q9 f268307i;

    /* renamed from: m, reason: collision with root package name */
    public u2 f268308m;

    /* renamed from: n, reason: collision with root package name */
    public q f268309n;

    /* renamed from: o, reason: collision with root package name */
    public final Context f268310o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f268311p;

    /* renamed from: q, reason: collision with root package name */
    public String f268312q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f268313r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f268314s;

    /* renamed from: t, reason: collision with root package name */
    public k6 f268315t;

    /* renamed from: u, reason: collision with root package name */
    public int f268316u;

    public g(FrameLayout photoLayout, z status, k kVar) {
        o.g(photoLayout, "photoLayout");
        o.g(status, "status");
        this.f268302d = photoLayout;
        this.f268303e = status;
        this.f268304f = kVar;
        this.f268305g = oh5.h.a(f.f268301d);
        this.f268306h = oh5.h.a(e.f268300d);
        this.f268310o = photoLayout.getContext();
        this.f268312q = String.valueOf(System.currentTimeMillis() + hashCode());
        this.f268315t = k6.DEFAULT;
        this.f268316u = -1;
    }

    public final void a(boolean z16, fn0.b config) {
        q9 q9Var;
        k kVar;
        o.g(config, "config");
        this.f268313r = true;
        FrameLayout frameLayout = this.f268302d;
        frameLayout.setVisibility(0);
        if (z16) {
            Object value = ((n) this.f268306h).getValue();
            o.f(value, "getValue(...)");
            q9Var = (q9) value;
        } else {
            Object value2 = ((n) this.f268305g).getValue();
            o.f(value2, "getValue(...)");
            q9Var = (q9) value2;
        }
        this.f268307i = q9Var;
        if (this.f268312q == null) {
            this.f268312q = String.valueOf(System.currentTimeMillis() + hashCode());
        }
        q9 q9Var2 = this.f268307i;
        if (q9Var2 != null) {
            n9 n9Var = new n9();
            n9Var.f383233b = true;
            n9Var.f383234c = false;
            n9Var.f383232a = p9.SCREEN;
            n9Var.f383238g = false;
            n9Var.f383240i = config.f231937o;
            n9Var.f383241j = 0;
            n9Var.f383235d = this.f268312q;
            q9Var2.d(n9Var);
        }
        q9 q9Var3 = this.f268307i;
        s sVarC = q9Var3 != null ? q9Var3.c(this.f268310o) : null;
        o.e(sVarC, "null cannot be cast to non-null type com.tencent.mm.view.MultiTalkDrawingView");
        u2 u2Var = (u2) sVarC;
        this.f268308m = u2Var;
        if (((v65.g) u2Var.getBaseBoardView()) != null && (kVar = this.f268304f) != null) {
            kVar.f303458c.contains(9);
        }
        u2 u2Var2 = this.f268308m;
        x65.e eVar = u2Var2 != null ? (x65.e) u2Var2.getBaseFooterView() : null;
        if (eVar != null) {
            eVar.setHideFooter(true);
        }
        u2 u2Var3 = this.f268308m;
        o.e(u2Var3, "null cannot be cast to non-null type com.tencent.mm.view.MultiTalkDrawingView");
        q presenter = u2Var3.getPresenter();
        this.f268309n = presenter;
        o.e(presenter, "null cannot be cast to non-null type com.tencent.mm.presenter.DrawingPresenter");
        ((qq4.n) presenter).f339148t = new b(this);
        frameLayout.addView(this.f268308m, new FrameLayout.LayoutParams(-1, -1));
        u2 u2Var4 = this.f268308m;
        if (u2Var4 != null) {
            u2Var4.setSelectedFeatureListener(new c(this));
        }
        q qVar = this.f268309n;
        if (qVar != null) {
            v vVar = (v) ((qq4.n) qVar).d(k6.DOODLE);
            if (vVar != null) {
                vVar.f247735o = new d(this);
            }
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        k6 k6Var = this.f268315t;
        k6 k6Var2 = k6.CROP_PHOTO;
        if (k6Var != k6Var2) {
            return false;
        }
        this.f268315t = k6.DEFAULT;
        q qVar = this.f268309n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).b(k6Var2, 1, null);
        }
        return true;
    }

    @Override // ki3.r2
    public void release() {
        Object value = ((n) this.f268305g).getValue();
        o.f(value, "getValue(...)");
        ((q9) value).f();
        Object value2 = ((n) this.f268306h).getValue();
        o.f(value2, "getValue(...)");
        ((q9) value2).f();
        FrameLayout frameLayout = this.f268302d;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        q qVar = this.f268309n;
        if (qVar != null) {
            ((qq4.n) qVar).o();
        }
    }

    @Override // ki3.r2
    public void reset() {
        k6 k6Var = k6.DEFAULT;
        this.f268315t = k6Var;
        q qVar = this.f268309n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        q qVar2 = this.f268309n;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, -1, null);
        }
    }
}
