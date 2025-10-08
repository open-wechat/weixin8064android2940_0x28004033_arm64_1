package mr2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import dz0.w6;
import l52.o0;
import l52.p1;
import vt.i0;
import wt.e0;
import wt.h0;

/* loaded from: classes13.dex */
public final class u extends UIComponent {

    /* renamed from: d */
    public final oh5.g f306350d;

    /* renamed from: e */
    public boolean f306351e;

    /* renamed from: f */
    public boolean f306352f;

    /* renamed from: g */
    public boolean f306353g;

    /* renamed from: h */
    public boolean f306354h;

    /* renamed from: i */
    public boolean f306355i;

    /* renamed from: m */
    public boolean f306356m;

    /* renamed from: n */
    public long f306357n;

    /* renamed from: o */
    public boolean f306358o;

    /* renamed from: p */
    public Bundle f306359p;

    /* renamed from: q */
    public boolean f306360q;

    /* renamed from: r */
    public boolean f306361r;

    /* renamed from: s */
    public ir2.e f306362s;

    /* renamed from: t */
    public boolean f306363t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f306350d = oh5.h.a(q.f306346d);
        this.f306358o = true;
    }

    public static void F3(u uVar, boolean z16, boolean z17, boolean z18, Long l16, int i16, Object obj) {
        boolean z19 = (i16 & 1) != 0 ? false : z16;
        boolean z26 = (i16 & 2) != 0 ? false : z17;
        boolean z27 = (i16 & 4) != 0 ? false : z18;
        Long l17 = (i16 & 8) != 0 ? null : l16;
        if (uVar.f306352f || uVar.f306360q) {
            uVar.B3().Q6(false);
            m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "tryToAddFloatBall doingFloatBallExitPageAnimation and ignore", null);
            return;
        }
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.P5).getValue()).p()).intValue();
        if (z19) {
            boolean z28 = iIntValue == 1 || iIntValue == 2;
            m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "tryToAddFloatBall, enableAutoFloatBall=" + z28 + ", hasTriggerAdd=" + uVar.f306360q, null);
            if (!(z28 && !uVar.f306360q)) {
                if (!(!uVar.f306360q && uVar.f306354h && uVar.f306355i && !p1.L.a().B1())) {
                    uVar.B3().Q6(false);
                    return;
                }
            }
        }
        boolean z29 = uVar.f306361r || !z19 || iIntValue == 2;
        o0 o0Var = p1.L;
        if (!o0Var.a().D2(z27, false)) {
            m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "addFloatBall: unable to add float ball", null);
            uVar.B3().Q6(false);
        } else if (uVar.E3(z27, true, z29, l17, z19, z26)) {
            uVar.f306356m = true;
            if (z26) {
                o0Var.a().E2(3);
            }
            kotlinx.coroutines.l.d(((w6) n0.c(w6.class)).U, null, null, new o(z27, z29, false, uVar, z26, null), 3, null);
        } else {
            m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "addFloatBall saveData failed", null);
            uVar.B3().Q6(false);
        }
        m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "handleExitAnimation backClose: " + z19, null);
    }

    public final MegaVideoFlutterActivity B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity");
        return (MegaVideoFlutterActivity) activity;
    }

    public final void C3() {
        this.f306351e = true;
        h0 h0Var = (h0) ((oh5.n) this.f306350d).getValue();
        if (h0Var != null) {
            ((xh1.k) h0Var).c(getActivity().getIntent(), getActivity().getWindow().getDecorView(), null, new r(this));
        }
    }

    public final void D3() {
        if (this.f306353g) {
            return;
        }
        o0 o0Var = p1.L;
        o0Var.a().f87720d.f87647t = false;
        o0Var.a().E1();
        o0Var.a().w2();
        this.f306353g = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean E3(boolean r17, boolean r18, boolean r19, java.lang.Long r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mr2.u.E3(boolean, boolean, boolean, java.lang.Long, boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x002a  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mr2.u.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        p1.L.a().R2();
        zh1.x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        if (xVarDa != null) {
            xVarDa.m0();
        }
        this.f306362s = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        p1.L.a().w1();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("FLOAT_BALL_KEY") : null;
        this.f306354h = !(stringExtra == null || stringExtra.length() == 0);
        this.f306355i = p1.L.a().Q2();
        if (intent != null) {
            this.f306357n = intent.getLongExtra("KEY_ENTER_PLAYING_FEED_ID", 0L);
        }
        this.f306358o = true;
        m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "onNewIntent %s", Boolean.valueOf(this.f306351e));
        if (this.f306354h && (getActivity() instanceof MMActivity)) {
            C3();
        }
        this.f306359p = getContext().getIntent().getExtras();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (!this.f306356m) {
            E3(true, false, false, null, false, false);
        }
        if (this.f306353g) {
            p1.L.a().F1();
        }
        p1 p1VarA = p1.L.a();
        zh1.x xVar = p1VarA.f87724h;
        if (xVar != null) {
            xVar.j0(p1VarA.f87720d);
        }
        this.f306353g = false;
        B3().N6();
        this.f306363t = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        zh1.x xVarDa;
        SwipeBackLayout swipeBackLayout;
        if (this.f306355i && this.f306354h && this.f306358o) {
            if (xh1.m.g(getIntent())) {
                xh1.m.a(getActivity(), false);
            }
            m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "onResume %s", Boolean.valueOf(this.f306351e));
            if (!this.f306351e) {
                D3();
            }
        } else {
            p1.V2(p1.L.a(), true, true, false, 4, null);
        }
        this.f306358o = false;
        if (xh1.m.g(getIntent()) && (swipeBackLayout = B3().getSwipeBackLayout()) != null) {
            swipeBackLayout.setNeedRequestActivityTranslucent(false);
            swipeBackLayout.d(true);
        }
        if (!this.f306354h && (xVarDa = ((i0) ((e0) n0.c(e0.class))).da()) != null) {
            xVarDa.e0();
        }
        if (this.f306363t) {
            B3().O6();
            this.f306363t = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
    }
}
