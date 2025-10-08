package com.tencent.mm.plugin.ting;

import android.os.Bundle;
import bd0.b1;
import bv4.n0;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.plugin.ting.uic.e0;
import com.tencent.mm.plugin.ting.uic.j0;
import com.tencent.mm.plugin.ting.uic.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.unit_rc.BaseObjectDef;
import d94.i0;
import do5.u;
import f74.f6;
import f74.k8;
import f74.m4;
import f74.n4;
import f74.o4;
import f74.p4;
import f74.q4;
import f74.u7;
import f74.v4;
import gf5.vc0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import lq1.v;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import p74.a;
import ph5.q1;
import qq1.c;
import rd5.t0;
import ta0.k;
import urgen.ur_2BA9.UR_5769;
import vj.h9;
import vj.i9;
import vt.b;
import x74.i;
import x74.l;
import xh1.m;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/ting/TingFlutterActivity;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "Lp74/a;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class TingFlutterActivity extends MMFlutterViewActivity implements a {
    public static int A = -1;
    public static boolean B;

    /* renamed from: v */
    public final String f164624v = "MicroMsg.TingFlutterActivity#" + hashCode();

    /* renamed from: w */
    public final g f164625w = h.a(new p4(this));

    /* renamed from: x */
    public final g f164626x = h.a(new n4(this));

    /* renamed from: y */
    public boolean f164627y;

    /* renamed from: z */
    public boolean f164628z;

    public static final void Q6(TingFlutterActivity tingFlutterActivity, boolean z16) {
        tingFlutterActivity.getClass();
        v4.e("finishUI withFloatBallAnimation: " + z16, tingFlutterActivity.getC());
        super.finish();
        if (z16) {
            tingFlutterActivity.overridePendingTransition(-1, -1);
        }
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity
    public boolean M6() {
        boolean zG = m.g(((z) d05.z.f207384a.a(this).a(z.class)).getActivity().getIntent());
        m2.j(getC(), "interceptEnterActivityStyle needEnterFloatBallAnimation " + zG, null);
        if (!zG) {
            return false;
        }
        overridePendingTransition(-1, nc.f196246b);
        return true;
    }

    /* renamed from: R6, reason: from getter */
    public String getC() {
        return this.f164624v;
    }

    public Object S6(Continuation continuation) {
        ((z) d05.z.f207384a.a(this).a(z.class)).f164849s = true;
        return f0.f319900a;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, bd0.b1
    public void Y3(b1 host) {
        o.g(host, "host");
        super.Y3(host);
        if (this.f164628z) {
            return;
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return A;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, ph5.z.y0(new Class[]{e0.class, z.class, i0.class, j0.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
        m2.j(getC(), "onBusinessPermissionDenied permission: " + str, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionGranted(String str) {
        m2.j(getC(), "onBusinessPermissionGranted permission: " + str, null);
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        v4.e("onCreate", getC());
        super.onCreate(bundle);
        u7 u7Var = (u7) ((k8) ((i9) n0.c(i9.class))).Ka();
        v4.g("cancelDelayTerminal", "MicroMsg.TingRouter");
        ((k) ((n) u7Var.f227041r).getValue()).b();
        d05.z zVar = d05.z.f207384a;
        ((e0) zVar.a(this).a(e0.class)).y2((m4) ((n) this.f164626x).getValue());
        ((e0) zVar.a(this).a(e0.class)).k0((o4) ((n) this.f164625w).getValue());
        kq1.a aVar = (kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, c.TingFlutterActivity);
        aVar.sd(this, qq1.a.Ting);
        aVar.xd(this, 40, 5, false);
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        v4.e("onDestroy", getC());
        B = false;
        super.onDestroy();
        String stringExtra = getIntent().getStringExtra("session_id");
        h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
        if (stringExtra == null) {
            stringExtra = "";
        }
        u7 u7Var = (u7) h9VarKa;
        v4.g("delayTerminal, sessionId: ".concat(stringExtra), "MicroMsg.TingRouter");
        if (o.b(stringExtra, u7Var.f227031e)) {
            if (((b) ((wt.z) n0.c(wt.z.class))).ma() == null) {
                u7.f227028x = System.currentTimeMillis();
                v4.g("delayTerminal with empty status destroyWithEmptyStatusTime=" + u7.f227028x, "MicroMsg.TingRouter");
            }
            v4.g("clearAppSessionId", "MicroMsg.TingRouter");
            u7Var.f227032f = vc0.TingScene_UnDefined;
            u7Var.f227031e = "";
            BaseObjectDef baseObjectDefIa = ((k8) ((i9) n0.c(i9.class))).Ia();
            if (baseObjectDefIa != null) {
                String sessionId = u7Var.f227031e;
                vc0 enterScene = u7Var.f227032f;
                o.g(sessionId, "sessionId");
                o.g(enterScene, "enterScene");
                UR_5769.UR_5DD9(((u) baseObjectDefIa).getCppPointer(), sessionId, enterScene.f245476d);
            }
            ((k) ((n) u7Var.f227041r).getValue()).c();
        } else {
            v4.g("delayTerminal, sessionId not match, return", "MicroMsg.TingRouter");
        }
        d05.z zVar = d05.z.f207384a;
        ((e0) zVar.a(this).a(e0.class)).x0((m4) ((n) this.f164626x).getValue());
        ((e0) zVar.a(this).a(e0.class)).P((o4) ((n) this.f164625w).getValue());
        A = -1;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        v4.e("onPause", getC());
        B = false;
        super.onPause();
        f6 f6Var = u7.f227023s;
        if (o.b(u7.f227025u, this)) {
            u7.f227025u = null;
        }
        N6();
        this.f164627y = true;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SwipeBackLayout swipeBackLayout;
        v4.e("onResume", getC());
        super.onResume();
        B = true;
        f6 f6Var = u7.f227023s;
        u7.f227025u = this;
        l lVar = l.f421331a;
        ((t0) t0.f344539d).g(i.f421327d);
        if (m.g(getIntent()) && (swipeBackLayout = getSwipeBackLayout()) != null) {
            swipeBackLayout.setNeedRequestActivityTranslucent(false);
            swipeBackLayout.d(true);
        }
        if (this.f164627y) {
            O6();
            this.f164627y = false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        v4.e("onSaveInstanceState", getC());
        this.f164628z = true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        v4.e("onStop", getC());
        B = false;
        super.onStop();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, bd0.r0
    public void pop() {
        kotlinx.coroutines.l.d(y0.b(), null, null, new q4(this, null), 3, null);
    }
}
