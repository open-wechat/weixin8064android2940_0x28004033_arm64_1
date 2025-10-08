package y62;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.MMPAGView;
import wq4.gu2;
import wq4.pm1;
import wq4.qm1;
import wq4.v61;
import wq4.ye4;

/* loaded from: classes3.dex */
public final class rw extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f431654m;

    /* renamed from: n */
    public final String f431655n;

    /* renamed from: o */
    public final String f431656o;

    /* renamed from: p */
    public kotlinx.coroutines.q2 f431657p;

    /* renamed from: q */
    public ye4 f431658q;

    /* renamed from: r */
    public boolean f431659r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431654m = "ShareDiscountBubbleController";
        this.f431655n = "finder_live_has_open_discount_page_" + rg0.m.i();
        this.f431656o = "finder_live_has_open_discount_page_prefix_";
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(y62.rw r19, wq4.ye4 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.rw.N3(y62.rw, wq4.ye4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MMPAGView O3() {
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.vc);
        if (mMPAGView == null) {
            return null;
        }
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.H1));
        return mMPAGView;
    }

    public final FrameBubbleContentLayout P3() {
        ViewGroup viewGroup = (ViewGroup) F3(R.id.r6v);
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        if (parent instanceof FrameBubbleContentLayout) {
            return (FrameBubbleContentLayout) parent;
        }
        return null;
    }

    public final TextView Q3() {
        return (TextView) findViewById(R.id.nhh);
    }

    public final void R3(ye4 ye4Var) {
        String string;
        String string2;
        String string3;
        j11.w0 w0Var = new j11.w0();
        gu2 gu2Var = (gu2) ye4Var.getCustom(5);
        String str = "";
        if (gu2Var == null || (string = gu2Var.getString(0)) == null) {
            string = "";
        }
        w0Var.f275952b = string;
        gu2 gu2Var2 = (gu2) ye4Var.getCustom(5);
        if (gu2Var2 == null || (string2 = gu2Var2.getString(1)) == null) {
            string2 = "";
        }
        w0Var.f275960f = string2;
        gu2 gu2Var3 = (gu2) ye4Var.getCustom(5);
        if (gu2Var3 != null && (string3 = gu2Var3.getString(2)) != null) {
            str = string3;
        }
        w0Var.f275950a = str;
        w0Var.H = h21.f3.TRANSPARENT;
        h21.e3 e3Var = h21.e3.DISABLED;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        w0Var.f275967k = 1177;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(B3(), w0Var);
    }

    public final void S3(String str, int i16, s65.v1 v1Var) {
        ld2.u.p(this, null, null, new ow(this, str, i16, v1Var, null), 3, null);
    }

    public final void T3() {
        boolean zW4 = ((zd2.v0) business(zd2.v0.class)).W4();
        String str = this.f431654m;
        if (!zW4) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startPolling liveStarted:" + ((zd2.v0) business(zd2.v0.class)).W4(), null);
            return;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f(34);
        pm1 pm1Var = new pm1();
        pm1Var.set(0, ((zd2.v0) business(zd2.v0.class)).f444185n);
        pm1Var.set(1, Long.valueOf(((zd2.x0) business(zd2.x0.class)).f444313m));
        pm1Var.set(2, ((zd2.c6) business(zd2.c6.class)).f443665u1);
        pm1Var.set(3, Boolean.valueOf(this.f431659r));
        pm1Var.set(4, Integer.valueOf((((zd2.c6) business(zd2.c6.class)).f443665u1.length() == 0 ? 1 : 0) ^ 1));
        com.tencent.mm.sdk.platformtools.m2.j(str, "start polling with req " + pm1Var.toJSON(), null);
        p9Var.e(34, pm1Var, new qw(this, qm1.class), true);
    }

    public final View findViewById(int i16) {
        View viewP3 = P3();
        if (viewP3 == null) {
            viewP3 = (ViewGroup) F3(R.id.r6v);
        }
        if (viewP3 != null) {
            return viewP3.findViewById(i16);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(34);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        T3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        String stringExtra;
        Intent intent;
        Intent intent2;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 == null || (intent2 = mMActivityA3.getIntent()) == null || (stringExtra = intent2.getStringExtra("KEY_ENTER_LIVE_PARAM_DISCOUNT_ACTIVITY_KEY")) == null) {
            stringExtra = "";
        }
        MMActivity mMActivityA32 = A3();
        if (mMActivityA32 != null && (intent = mMActivityA32.getIntent()) != null) {
            intent.putExtra("KEY_ENTER_LIVE_PARAM_DISCOUNT_ACTIVITY_KEY", "");
        }
        boolean z16 = stringExtra.length() > 0;
        String str = this.f431654m;
        if (z16) {
            zd2.c6 c6Var = (zd2.c6) business(zd2.c6.class);
            c6Var.getClass();
            c6Var.f443665u1 = stringExtra;
            this.f431659r = true;
            com.tencent.mm.sdk.platformtools.m2.j(str, "enter live with activity key ".concat(stringExtra), null);
        }
        T3();
        if ((pluginLayout instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) pluginLayout : null) == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, pluginLayout + " is not owner", null);
            return;
        }
        ah0.v.x(((zd2.c6) business(zd2.c6.class)).f443663t1, (androidx.lifecycle.y) pluginLayout, new kw(this));
        FrameBubbleContentLayout frameBubbleContentLayoutP3 = P3();
        if (frameBubbleContentLayoutP3 != null) {
            frameBubbleContentLayoutP3.setSceneStateListener(new nw(this));
        }
        FrameBubbleContentLayout frameBubbleContentLayoutP32 = P3();
        if (frameBubbleContentLayoutP32 != null) {
            frameBubbleContentLayoutP32.b();
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        MMPAGView mMPAGViewO3 = O3();
        if (mMPAGViewO3 != null) {
            mMPAGViewO3.n();
        }
        kotlinx.coroutines.q2 q2Var = this.f431657p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(34);
    }
}
