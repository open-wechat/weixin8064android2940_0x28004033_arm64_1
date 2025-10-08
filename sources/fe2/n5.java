package fe2;

import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderObject;
import qb2.nc;
import wq4.bj1;
import wq4.jp1;
import wq4.tz3;

/* loaded from: classes3.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f228245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f228246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(p5 p5Var, FinderObject finderObject) {
        super(0);
        this.f228245d = p5Var;
        this.f228246e = finderObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    @Override // di5.a
    public Object invoke() {
        td2.c cVar;
        ?? r56;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        jp1 liveInfo;
        LiveConfig liveConfig;
        p5 p5Var = this.f228245d;
        long j16 = ((zd2.x0) p5Var.c(zd2.x0.class)).f444313m;
        StringBuilder sb6 = new StringBuilder("localId:");
        sb6.append(j16);
        sb6.append(" fetchId:");
        FinderObject finderObject = this.f228246e;
        sb6.append(finderObject.getId());
        String string = sb6.toString();
        String str = p5Var.f228274f;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (j16 != 0 && finderObject.getId() == j16 && (cVar = p5Var.f389183c) != null) {
            ((zd2.v0) p5Var.c(zd2.v0.class)).Y5(finderObject);
            zd2.x0 x0Var = (zd2.x0) p5Var.c(zd2.x0.class);
            String sessionBuffer = finderObject.getSessionBuffer();
            if (sessionBuffer == null) {
                sessionBuffer = "";
            }
            x0Var.f444322v = sessionBuffer;
            jp1 liveInfo2 = finderObject.getLiveInfo();
            if (liveInfo2 != null) {
                ((zd2.x0) p5Var.c(zd2.x0.class)).X3(liveInfo2);
                bj1 bj1Var = (bj1) liveInfo2.getCustom(45);
                if (bj1Var != null) {
                    com.tencent.mm.plugin.finder.assist.t3.f97072a.a((zd2.v0) p5Var.c(zd2.v0.class), "handleOnGetFeedObject", bj1Var);
                }
                tz3 tz3Var = (tz3) liveInfo2.getCustom(23);
                if (tz3Var != null) {
                    ((zd2.x0) p5Var.c(zd2.x0.class)).f444316p = tz3Var;
                }
                xd2.m mVar = p5Var.f389184d;
                LiveConfig liveConfig2 = mVar != null ? mVar.f422690d : null;
                if (liveConfig2 != null) {
                    liveConfig2.f64540e = liveInfo2.getLong(0);
                }
                xd2.m mVar2 = p5Var.f389184d;
                if ((mVar2 == null || (liveConfig = mVar2.f422690d) == null || !liveConfig.F) ? false : true) {
                    zd2.v0 v0Var = (zd2.v0) p5Var.c(zd2.v0.class);
                    xd2.m mVar3 = p5Var.f389184d;
                    v0Var.Y4 = mVar3 != null ? mVar3.f422694h : null;
                }
                xd2.m mVar4 = p5Var.f389184d;
                LiveConfig liveConfig3 = mVar4 != null ? mVar4.f422690d : null;
                if (liveConfig3 != null) {
                    liveConfig3.F = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "reset staticConfig forceFetchObject!", null);
            }
            FinderObject finderObject2 = ((zd2.v0) p5Var.c(zd2.v0.class)).f444180m;
            if ((finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null || liveInfo.getInteger(17) != 1) ? false : true) {
                com.tencent.mm.plugin.finder.live.view.k0.fillBlurBg$default(cVar, ((zd2.v0) p5Var.c(zd2.v0.class)).f444185n, false, 2, null);
            }
            td2.c cVar2 = p5Var.f389183c;
            if (cVar2 == null || (data = cVar2.getData()) == null || (liveRoomControllerStore = data.f422692f) == null) {
                r56 = 0;
            } else {
                r56 = 0;
                nc.h(nc.f334681a, p5Var.f389186a, liveRoomControllerStore, cVar, 0, p5Var.f389185e, 8, null);
            }
            d9.e(d9.f96622a, "RV_VISITOR_" + ((zd2.x0) p5Var.c(zd2.x0.class)).f444317q.getLong(r56), y8.f97225q.f97187b, null, false, false, false, 60, null);
            cVar.showProgress();
            cVar.showBlurBg();
            td2.c cVar3 = p5Var.f389183c;
            if (cVar3 != 0) {
                cVar3.prepareToStart(r56);
            }
        }
        return oh5.f0.f319900a;
    }
}
