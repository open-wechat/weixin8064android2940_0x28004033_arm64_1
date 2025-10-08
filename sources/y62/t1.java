package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.HashSet;
import wq4.ng1;

/* loaded from: classes.dex */
public final class t1 extends hb implements c8 {

    /* renamed from: p, reason: collision with root package name */
    public final int f431744p;

    /* renamed from: q, reason: collision with root package name */
    public final androidx.lifecycle.j0 f431745q;

    /* renamed from: r, reason: collision with root package name */
    public final HashSet f431746r;

    /* renamed from: s, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431747s;

    /* renamed from: t, reason: collision with root package name */
    public int f431748t;

    /* renamed from: u, reason: collision with root package name */
    public long f431749u;

    /* renamed from: v, reason: collision with root package name */
    public String f431750v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        yc2.n3 n3Var = yc2.n3.f434160e;
        this.f431744p = 9;
        this.f431745q = new androidx.lifecycle.j0();
        this.f431746r = new HashSet();
    }

    @Override // y62.c8
    public void R2() {
        Y3("autoDismiss", false);
    }

    @Override // y62.hb
    public void V3(ng1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        super.V3(info);
        if (info.getInteger(0) == 3) {
            this.f431745q.postValue(info);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y3(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            r0 = 1
            androidx.lifecycle.j0 r1 = r4.f431745q
            r2 = 0
            if (r6 == 0) goto L1f
            android.view.View r6 = r4.S3(r4)
            r3 = 0
            if (r6 == 0) goto L14
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L14
            r3 = r0
        L14:
            if (r3 != 0) goto L17
            goto L1f
        L17:
            java.lang.Object r6 = r1.getValue()
            r1.setValue(r6)
            goto L22
        L1f:
            r1.setValue(r2)
        L22:
            r4.O3(r5, r4)
            kotlinx.coroutines.q2 r5 = r4.f431747s
            if (r5 == 0) goto L2c
            kotlinx.coroutines.o2.a(r5, r2, r0, r2)
        L2c:
            r4.f431747s = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.t1.Y3(java.lang.String, boolean):void");
    }

    public final void a4(int i16, int i17, Long l16) {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o("entrance_type", i17);
        gVar.h("entrance_id", l16);
        gVar.o("strategy_id", this.f431748t);
        gVar.p("guide_live_id", this.f431749u);
        gVar.h("guide_finderusername", this.f431750v);
        pp2.qa.wf(qaVar, 36L, gVar.toString(), null, 4, null);
    }

    public final void b4(int i16) {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434393w2;
        lf0.g gVar = new lf0.g();
        gVar.o("strategy_id", this.f431748t);
        gVar.o("type", i16);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // y62.c8
    public String getTag() {
        return "FinderCreateLiveGuideController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "onViewMount", null);
        this.f431745q.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new o1(this));
    }

    @Override // y62.hb, d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        Y3("onViewUnmount", true);
        super.onViewUnmount(pluginLayout);
    }
}
