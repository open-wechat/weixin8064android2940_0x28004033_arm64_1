package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.hu1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class g2 extends d72.b implements h72.c {

    /* renamed from: m */
    public int f430694m;

    /* renamed from: n */
    public int f430695n;

    /* renamed from: o */
    public long f430696o;

    /* renamed from: p */
    public boolean f430697p;

    /* renamed from: q */
    public boolean f430698q;

    /* renamed from: r */
    public final f2 f430699r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        hu1 hu1Var = ((zd2.x0) business(zd2.x0.class)).f444318r;
        this.f430694m = hu1Var != null ? hu1Var.getInteger(0) : 0;
        hu1 hu1Var2 = ((zd2.x0) business(zd2.x0.class)).f444318r;
        this.f430695n = hu1Var2 != null ? hu1Var2.getInteger(1) : 0;
        this.f430699r = new f2(store, this);
    }

    public static final void N3(g2 g2Var) {
        g2Var.getClass();
        if (md2.k4.f304092a.B1() || !g2Var.f430698q) {
            return;
        }
        g2Var.f430698q = false;
        LiveRoomControllerStore store = g2Var.getStore();
        kotlin.jvm.internal.o.g(store, "<this>");
        d72.y.f208552a.i(store, new h72.e(store));
        qb2.nc.f334681a.S(false);
    }

    public static void S3(g2 g2Var, int i16, int i17, int i18, Object obj) throws JSONException {
        if ((i18 & 1) != 0) {
            l92.c cVar = (l92.c) ((zd2.d4) g2Var.business(zd2.d4.class)).B.getValue();
            i16 = cVar != null ? cVar.f296820d : 0;
        }
        if ((i18 & 2) != 0) {
            l92.c cVar2 = (l92.c) ((zd2.d4) g2Var.business(zd2.d4.class)).B.getValue();
            i17 = cVar2 != null ? cVar2.f296821e : 0;
        }
        g2Var.R3(i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0035  */
    @Override // h72.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void O1(l92.b r8) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "micInfoData"
            kotlin.jvm.internal.o.g(r8, r0)
            int r0 = r8.f296813f
            if (r0 == 0) goto L61
            int r1 = r7.f430694m
            java.lang.Class<yc2.p0> r2 = yc2.p0.class
            int r8 = r8.f296814g
            if (r1 != r0) goto L15
            int r3 = r7.f430695n
            if (r3 == r8) goto L4c
        L15:
            int r3 = r7.f430695n
            java.lang.String r4 = "FinderLiveCommonController"
            java.lang.String r5 = "onLiveModeChange"
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r6)
            md2.k4 r4 = md2.k4.f304092a
            boolean r4 = r4.B1()
            if (r4 != 0) goto L3f
            ei0.v0 r4 = r7.D3()
            if (r4 == 0) goto L35
            boolean r4 = r4.V()
            r5 = 1
            if (r4 != r5) goto L35
            goto L36
        L35:
            r5 = 0
        L36:
            if (r5 != 0) goto L39
            goto L3f
        L39:
            r7.R3(r1, r3)
            r7.T3()
        L3f:
            r7.f430694m = r0
            r7.f430695n = r8
            bv4.m r1 = bv4.n0.c(r2)
            yc2.p0 r1 = (yc2.p0) r1
            r1.Ka(r0, r8)
        L4c:
            md2.k4 r8 = md2.k4.f304092a
            boolean r8 = r8.B1()
            if (r8 != 0) goto L61
            bv4.m r8 = bv4.n0.c(r2)
            yc2.p0 r8 = (yc2.p0) r8
            org.json.JSONObject r0 = r7.P3()
            r8.Af(r0)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.g2.O1(l92.b):void");
    }

    public final JSONObject O3() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        hu1 hu1Var = ((zd2.x0) business(zd2.x0.class)).f444318r;
        jSONObject.put("live_mode_type", hu1Var != null ? hu1Var.getInteger(0) : 0);
        hu1 hu1Var2 = ((zd2.x0) business(zd2.x0.class)).f444318r;
        jSONObject.put("live_sub_mode_type", hu1Var2 != null ? hu1Var2.getInteger(1) : 0);
        return jSONObject;
    }

    public final JSONObject P3() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        l92.c cVar = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        jSONObject.put("live_mode_type", cVar != null ? cVar.f296820d : 0);
        l92.c cVar2 = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        jSONObject.put("live_sub_mode_type", cVar2 != null ? cVar2.f296821e : 0);
        return jSONObject;
    }

    public final void Q3() {
        if (md2.k4.f304092a.B1()) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Md(O3());
            return;
        }
        hu1 hu1Var = ((zd2.x0) business(zd2.x0.class)).f444318r;
        this.f430694m = hu1Var != null ? hu1Var.getInteger(0) : 0;
        hu1 hu1Var2 = ((zd2.x0) business(zd2.x0.class)).f444318r;
        this.f430695n = hu1Var2 != null ? hu1Var2.getInteger(1) : 0;
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ka(this.f430694m, this.f430695n);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Af(O3());
    }

    public final void R3(int i16, int i17) throws JSONException {
        if (md2.k4.f304092a.B1() || !this.f430697p) {
            return;
        }
        this.f430697p = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonController", "onMicEnd currentSubSessionId: " + this.f430696o + " liveMode: " + i16 + " liveSubMode: " + i17, null);
        U3(2, i16, i17);
    }

    public final void T3() throws JSONException {
        if (md2.k4.f304092a.B1() || this.f430697p) {
            return;
        }
        this.f430697p = true;
        this.f430696o = nt0.kc.c();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonController", "onMicStart currentSubSessionId: " + this.f430696o + " liveMode: " + P3(), null);
        l92.c cVar = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        int i16 = cVar != null ? cVar.f296820d : 0;
        l92.c cVar2 = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        U3(1, i16, cVar2 != null ? cVar2.f296821e : 0);
    }

    public final void U3(int i16, int i17, int i18) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("apply_type", ((zd2.d4) business(zd2.d4.class)).f443717x0);
        jSONObject.put("live_mode_type", i17);
        jSONObject.put("live_sub_mode_type", i18);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("SubSessionId", this.f430696o);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonController", "reportMic21084 type: " + i16 + " json: " + jSONObject + " currentSubSessionId: " + this.f430696o, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Pa((yc2.p0) mVarC, yc2.q3.f434368o2, strR, 0L, null, null, jSONObject2.toString(), null, null, 220, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
        ei0.v0 v0VarD3 = D3();
        if (v0VarD3 == null) {
            return;
        }
        v0VarD3.f221515y0 = this.f430699r;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        ei0.v0 v0VarD3 = D3();
        if (v0VarD3 != null) {
            v0VarD3.f221515y0 = null;
        }
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        h0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "clearAnchorBaseChnlExtra", null);
        h0Var.f433917d = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        Q3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        Q3();
    }
}
