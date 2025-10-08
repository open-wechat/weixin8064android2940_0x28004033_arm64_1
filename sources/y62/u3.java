package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONObject;
import wq4.ng1;

/* loaded from: classes.dex */
public final class u3 extends hb implements c8 {

    /* renamed from: p, reason: collision with root package name */
    public final androidx.lifecycle.j0 f431878p;

    /* renamed from: q, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431879q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431878p = new androidx.lifecycle.j0();
    }

    @Override // y62.c8
    public void R2() {
        Y3("autoDismiss", false);
    }

    @Override // y62.hb
    public void V3(ng1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        super.V3(info);
        if (info.getInteger(0) == 4) {
            this.f431878p.postValue(info);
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
            androidx.lifecycle.j0 r1 = r4.f431878p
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
            kotlinx.coroutines.q2 r5 = r4.f431879q
            if (r5 == 0) goto L2c
            kotlinx.coroutines.o2.a(r5, r2, r0, r2)
        L2c:
            r4.f431879q = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.u3.Y3(java.lang.String, boolean):void");
    }

    public final void a4(long j16, String str) {
        kotlinx.coroutines.q2 q2Var = this.f431879q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431879q = ld2.u.p(this, null, null, new p3(str, j16, this, null), 3, null);
    }

    public final void b4(int i16) {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434352f2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i16);
        jSONObject.put("notice_id", 0);
        jSONObject.put("notice_type", 2);
        yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // y62.c8
    public String getTag() {
        return "FinderLiveSubscribeNextLiveGuideController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubscribeNextLiveGuideController", "onViewMount", null);
        this.f431878p.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new q3(this));
    }

    @Override // y62.hb, d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewUnmount(pluginLayout);
        Y3("onViewUnmount", true);
    }
}
