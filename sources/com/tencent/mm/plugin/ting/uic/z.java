package com.tencent.mm.plugin.ting.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import b94.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import dz0.w6;
import f74.j4;
import f74.k8;
import f74.u7;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import pa0.m4;
import pa0.z2;
import pp2.f5;
import rd5.t0;
import rd5.u0;
import vj.h9;
import vj.i9;
import vj.k9;
import vj.q8;
import vj.u8;

/* loaded from: classes9.dex */
public class z extends UIComponent implements i {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f164837d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f164838e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f164839f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f164840g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f164841h;

    /* renamed from: i, reason: collision with root package name */
    public p74.b f164842i;

    /* renamed from: m, reason: collision with root package name */
    public p74.b f164843m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f164844n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f164845o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f164846p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f164847q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f164848r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f164849s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164837d = oh5.h.a(t.f164832d);
        this.f164838e = oh5.h.a(o.f164818d);
        this.f164839f = oh5.h.a(y.f164836d);
        this.f164840g = oh5.h.a(new x(activity));
        this.f164841h = oh5.h.a(p.f164822d);
        oh5.h.a(new u(activity));
    }

    public static final void D3(Continuation continuation, boolean z16) {
        try {
            continuation.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
        } catch (Exception e16) {
            m2.n("MicroMsg.TingFloatBallAnimationUIC", e16, "exitWithAnimation exception", new Object[0]);
        }
    }

    public final boolean B3(p74.b bVar) {
        boolean zE;
        xh1.m.a(getActivity(), false);
        wt.h0 h0Var = (wt.h0) ((oh5.n) this.f164837d).getValue();
        if (h0Var != null) {
            zE = ((xh1.k) h0Var).e(null, getActivity().getWindow().getDecorView(), null, new q(), new r(bVar, this));
        } else {
            zE = false;
        }
        if (zE) {
            p74.b bVar2 = this.f164843m;
            if (bVar2 != null) {
                bVar2.onAnimationStart();
            }
            F3(false);
        }
        return zE;
    }

    public final void C3() {
        if (this.f164847q) {
            return;
        }
        x74.l lVar = x74.l.f421331a;
        x74.l.f421334d = null;
        u0 u0Var = t0.f344539d;
        x74.j jVar = x74.j.f421328d;
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(jVar, 3000L, false);
        if (getActivity().isFinishing() && ((k8) ((i9) bv4.n0.c(i9.class))).Sa()) {
            ((k8) ((i9) bv4.n0.c(i9.class))).Zb();
        }
    }

    public final wt.a0 E3() {
        return (wt.a0) ((oh5.n) this.f164838e).getValue();
    }

    public final void F3(boolean z16) {
        if (!((z2) ((q8) bv4.n0.c(q8.class))).Fa()) {
            wt.a0 a0VarE3 = E3();
            if (a0VarE3 != null) {
                ((bi1.a0) a0VarE3).f16238r = z16;
                return;
            }
            return;
        }
        h84.l lVar = t1.f13502a;
        h84.a aVar = lVar != null ? lVar.f259920g : null;
        if (aVar == null) {
            return;
        }
        if (!(aVar instanceof u84.b)) {
            m2.e("MicroMsg.TingFloatBallAnimationUIC", "markNeedEnterTranslation floatBallHelper invalid", null);
            return;
        }
        u84.b bVar = (u84.b) aVar;
        bVar.f259904s = z16;
        bVar.f87720d.f87646s = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean G3() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.uic.z.G3():boolean");
    }

    public final void I3() {
        if (this.f164846p) {
            return;
        }
        h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
        boolean zB = kotlin.jvm.internal.o.b(((u7) h9VarKa).f227031e, getIntent().getStringExtra("session_id"));
        Object objE3 = E3();
        if (objE3 != null) {
            ((com.tencent.mm.plugin.ball.service.d) objE3).E1();
        }
        if (zB) {
            ((j4) ((u8) bv4.n0.c(u8.class))).fa(false);
            ((j4) ((u8) bv4.n0.c(u8.class))).ga(false);
        }
        this.f164846p = true;
    }

    public final void J3() {
        Object value = ((oh5.n) this.f164839f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((m4) ((k9) value)).Fa(((Number) ((oh5.n) this.f164840g).getValue()).intValue(), false);
        boolean zB = kotlin.jvm.internal.o.b(((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).f227031e, getIntent().getStringExtra("session_id"));
        boolean zG3 = G3();
        m2.j("MicroMsg.TingFloatBallAnimationUIC", "tryShowTingFloatBall exitNotAddFloatBall: " + this.f164848r + ", canAddFloatBall: " + zG3 + ", isSessionValid: " + zB, null);
        if (this.f164848r || !zB || ((w6) ((f5) bv4.n0.c(f5.class))).Oe()) {
            C3();
            return;
        }
        if (!zG3) {
            F3(true);
            ((j4) ((u8) bv4.n0.c(u8.class))).fa(true);
            C3();
        } else {
            F3(true);
            wt.a0 a0VarE3 = E3();
            if (a0VarE3 != null) {
                ((bi1.a0) a0VarE3).m2();
            }
            ((j4) ((u8) bv4.n0.c(u8.class))).fa(true);
            ((j4) ((u8) bv4.n0.c(u8.class))).ga(true);
        }
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void P(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f164843m = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(boolean r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.uic.z.d(boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void k0(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f164843m = listener;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f164844n = true;
        wt.h0 h0Var = (wt.h0) ((oh5.n) this.f164837d).getValue();
        if (h0Var != null) {
            ((xh1.k) h0Var).c(getActivity().getIntent(), getActivity().getWindow().getDecorView(), new v(), new w(this));
        }
        Object value = ((oh5.n) this.f164839f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((m4) ((k9) value)).Fa(((Number) ((oh5.n) this.f164840g).getValue()).intValue(), true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        J3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        Object objE3;
        super.onPause();
        if (this.f164846p && (objE3 = E3()) != null) {
            ((com.tencent.mm.plugin.ball.service.d) objE3).F1();
        }
        this.f164846p = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (!this.f164844n) {
            I3();
        }
        if (xh1.m.g(getIntent())) {
            xh1.m.a(getActivity(), false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        this.f164849s = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (this.f164849s) {
            J3();
        }
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void x0(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f164842i = null;
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void y2(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f164842i = listener;
    }
}
