package pi3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.nk;
import kotlinx.coroutines.r3;

/* loaded from: classes3.dex */
public final class n0 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f327618f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f327619g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f327620h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f327621i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f327622m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f327623n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f327624o;

    /* renamed from: p, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f327625p;

    /* renamed from: q, reason: collision with root package name */
    public kotlinx.coroutines.q2 f327626q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ui3.z status, ViewGroup parent) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f327618f = parent;
        this.f327619g = oh5.h.a(new b0(this));
        this.f327620h = oh5.h.a(new k0(this));
        this.f327621i = oh5.h.a(new l0(this));
        this.f327622m = oh5.h.a(new z(this));
        this.f327623n = oh5.h.a(new a0(this));
        this.f327624o = oh5.h.a(new m0(this));
        this.f327625p = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null)));
    }

    public final View A() {
        Object value = this.f327619g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final qe0.u0 B() {
        return (qe0.u0) this.f327624o.getValue();
    }

    @Override // ki3.r2
    public void onAttach() {
        B().N3(4, new g0(this));
        this.f327626q = kotlinx.coroutines.l.d(this.f327625p, null, null, new j0(this, null), 3, null);
    }

    @Override // ki3.r2
    public void onDetach() {
        kotlinx.coroutines.q2 q2Var = this.f327626q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        z(false);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        Object value = ((oh5.n) this.f327620h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).setOnClickListener(new c0(this));
        Object value2 = ((oh5.n) this.f327621i).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((TextView) value2).setOnClickListener(new d0(this));
        Object value3 = ((oh5.n) this.f327622m).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((View) value3).setOnClickListener(new e0(this));
        Object value4 = ((oh5.n) this.f327623n).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((View) value4).setOnClickListener(new f0(this));
        ViewGroup.LayoutParams layoutParams = A().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin += nk.c(A().getContext());
        A().setLayoutParams(layoutParams2);
    }

    public final void z(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoCropPlugin", "changeUndoState >> " + z16, null);
        oh5.g gVar = this.f327621i;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setEnabled(z16);
        int i16 = z16 ? R.color.f36102ac5 : R.color.ac6;
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((TextView) value2).setTextColor(is4.a.d(this.f327618f.getContext(), i16));
    }
}
