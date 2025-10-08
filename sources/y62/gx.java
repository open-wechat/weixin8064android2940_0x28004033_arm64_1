package y62;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagFont;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import wq4.d42;
import wq4.e42;
import wq4.v61;

/* loaded from: classes3.dex */
public final class gx extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f430778m;

    /* renamed from: n, reason: collision with root package name */
    public uk2.c f430779n;

    /* renamed from: o, reason: collision with root package name */
    public final androidx.lifecycle.j0 f430780o;

    /* renamed from: p, reason: collision with root package name */
    public RfxPagFile f430781p;

    /* renamed from: q, reason: collision with root package name */
    public RfxPagFile f430782q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430778m = "ShopCouponBubbleController";
        this.f430780o = new androidx.lifecycle.j0(null);
    }

    public static final void N3(gx gxVar) {
        ViewGroup targetLayout;
        WeImageView weImageView;
        FrameBubbleContentLayout frameBubbleContentLayoutQ3 = gxVar.Q3();
        if (frameBubbleContentLayoutQ3 == null || (targetLayout = frameBubbleContentLayoutQ3.getTargetLayout()) == null || (weImageView = (WeImageView) targetLayout.findViewById(R.id.odl)) == null) {
            return;
        }
        MMPAGView mMPAGViewP3 = gxVar.P3();
        weImageView.setImageBitmap(mMPAGViewP3 != null ? mMPAGViewP3.getBitmap() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(y62.gx r9, wq4.e42 r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.gx.O3(y62.gx, wq4.e42, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MMPAGView P3() {
        View viewQ3 = Q3();
        if (viewQ3 == null) {
            viewQ3 = (ViewGroup) F3(R.id.rp7);
        }
        MMPAGView mMPAGView = (MMPAGView) (viewQ3 != null ? viewQ3.findViewById(R.id.f39789vc) : null);
        if (mMPAGView == null) {
            return null;
        }
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(true);
        return mMPAGView;
    }

    public final FrameBubbleContentLayout Q3() {
        ViewGroup viewGroup = (ViewGroup) F3(R.id.rp7);
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        if (parent instanceof FrameBubbleContentLayout) {
            return (FrameBubbleContentLayout) parent;
        }
        return null;
    }

    public final void R3() {
        boolean zW4 = ((zd2.v0) business(zd2.v0.class)).W4();
        String str = this.f430778m;
        if (!zW4) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startPolling liveStarted:" + ((zd2.v0) business(zd2.v0.class)).W4(), null);
            return;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f(34);
        d42 d42Var = new d42();
        com.tencent.mm.sdk.platformtools.m2.j(str, "start polling with req " + d42Var.toJSON(), null);
        p9Var.e(45, d42Var, new bx(this, e42.class), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(45);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        R3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        androidx.lifecycle.y yVar = pluginLayout instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) pluginLayout : null;
        String str = this.f430778m;
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, pluginLayout + " is not owner", null);
            return;
        }
        try {
            RfxPagFont.RegisterFont(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets(), "fonts/WeChatSansSS-Bold.ttf");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "register font failed", new Object[0]);
        }
        FrameBubbleContentLayout frameBubbleContentLayoutQ3 = Q3();
        if (frameBubbleContentLayoutQ3 != null) {
            frameBubbleContentLayoutQ3.b();
        }
        FrameBubbleContentLayout frameBubbleContentLayoutQ32 = Q3();
        if (frameBubbleContentLayoutQ32 != null) {
            frameBubbleContentLayoutQ32.setOnClickListener(new sw(this));
        }
        View viewG3 = G3(R.id.rly, R.id.rlx);
        if (viewG3 != null) {
            uk2.c cVar = this.f430779n;
            if (cVar == null) {
                cVar = new uk2.c(viewG3, this);
                cVar.f373619d = new tw(this);
            }
            this.f430779n = cVar;
        }
        androidx.lifecycle.j0 j0Var = this.f430780o;
        j0Var.removeObservers(yVar);
        ah0.v.x(j0Var, yVar, new vw(this));
        FrameBubbleContentLayout frameBubbleContentLayoutQ33 = Q3();
        if (frameBubbleContentLayoutQ33 != null) {
            frameBubbleContentLayoutQ33.setSceneStateListener(new ax(this));
        }
        R3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        MMPAGView mMPAGViewP3 = P3();
        if (mMPAGViewP3 != null) {
            mMPAGViewP3.n();
        }
        this.f430779n = null;
    }
}
