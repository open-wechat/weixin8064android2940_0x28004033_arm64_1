package de2;

import android.hardware.camera2.CameraAccessException;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.FeedLiveLifeEvent;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.assist.z8;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import nt0.kc;
import org.json.JSONException;
import qb2.dd;
import qb2.nc;
import qb2.u8;
import wq4.jp1;
import wq4.or0;
import wq4.sx3;
import wq4.v61;
import wq4.w61;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f210330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v61 f210331f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(k4 k4Var, int i16, v61 v61Var) {
        super(0);
        this.f210329d = k4Var;
        this.f210330e = i16;
        this.f210331f = v61Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, CameraAccessException {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        or0 or0Var;
        sx3 sx3Var;
        k4 k4Var = this.f210329d;
        ((zd2.v0) k4Var.c(zd2.v0.class)).Y6(this.f210330e);
        u8 u8Var = u8.f334992a;
        u8Var.h(k4Var.f389186a);
        tb2.e eVar = k4Var.f389186a;
        v61 v61Var = this.f210331f;
        String string = v61Var.getString(38);
        w61 w61Var = (w61) v61Var.getCustom(85);
        u8Var.i(eVar, string, (w61Var == null || (sx3Var = (sx3) w61Var.getCustom(12)) == null) ? null : sx3Var.getString(1));
        u8Var.f(k4Var.f389186a);
        jp1 jp1Var = (jp1) v61Var.getCustom(3);
        boolean zY = ah0.v.y(jp1Var != null ? jp1Var.getInteger(37) : 0, 64);
        String str = k4Var.f210430f;
        com.tencent.mm.sdk.platformtools.m2.j(str, "#handleJoinResp.setAnchorStatus isBizMode=" + zY, null);
        if (!zY) {
            u8Var.g(k4Var.f389186a, (or0) v61Var.getCustom(24));
        }
        jp1 jp1Var2 = (jp1) v61Var.getCustom(3);
        String string2 = (jp1Var2 == null || (or0Var = (or0) jp1Var2.getCustom(40)) == null) ? null : or0Var.getString(1);
        if (!(string2 == null || string2.length() == 0)) {
            ((zd2.d) k4Var.c(zd2.d.class)).B3(zY);
        }
        u8Var.c(k4Var.f389186a);
        md2.k4 k4Var2 = md2.k4.f304092a;
        if (k4Var2.x2(((zd2.d4) k4Var.c(zd2.d4.class)).T.f405535d) || k4Var2.y2(((zd2.d4) k4Var.c(zd2.d4.class)).T.f405535d) || k4Var2.w2(((zd2.d4) k4Var.c(zd2.d4.class)).T.f405535d)) {
            u8Var.e(k4Var.f389186a);
        }
        if (!((zd2.v0) k4Var.c(zd2.v0.class)).Y3()) {
            th0.q qVar = k4Var.f389174e;
            gi0.c cVar = gi0.b.f247236a;
            if (!(qVar != null && qVar.P == cVar.d().f270169e) && nc.f334681a.l() && !((zd2.x0) k4Var.c(zd2.x0.class)).R3()) {
                StringBuilder sb6 = new StringBuilder("fps Change, oldFps:");
                th0.q qVar2 = k4Var.f389174e;
                sb6.append(qVar2 != null ? Integer.valueOf(qVar2.P) : null);
                sb6.append(" newFps:");
                sb6.append(cVar.d().f270169e);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                s9 s9Var = k4Var.f210434h;
                if (s9Var != null) {
                    s9.C1(s9Var, false, false, 3, null);
                }
            }
        }
        dd ddVarG = k4Var.g();
        if (ddVarG != null) {
            dd.f(ddVarG, ((zd2.x0) k4Var.c(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) k4Var.c(zd2.x0.class)).f444313m, ((zd2.x0) k4Var.c(zd2.x0.class)).f444321u, 2, null, 16, null);
        }
        ((zd2.v0) k4Var.c(zd2.v0.class)).f444144f2 = SystemClock.elapsedRealtimeNanos();
        td2.a aVar = k4Var.f389172c;
        if (aVar != null) {
            aj0.c.e(aVar, aj0.b.f3784n, null, 2, null);
        }
        td2.a aVar2 = k4Var.f389172c;
        if (aVar2 != null && (data = aVar2.getData()) != null && (liveRoomControllerStore = data.f422692f) != null) {
            d72.y.f208552a.h(liveRoomControllerStore, v61Var);
        }
        new FeedLiveLifeEvent().e();
        com.tencent.mm.plugin.finder.assist.u8.c(com.tencent.mm.plugin.finder.assist.u8.f97112a, y8.D.f97187b, null, false, true, 6, null);
        z8.f97264c = kc.a();
        z8.c(z8.f97262a, k4Var.f389186a, 17, 0, "anchorSuccLive", null, 16, null);
        return oh5.f0.f319900a;
    }
}
