package s72;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.pa;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k9;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p2 f353187d;

    /* renamed from: e */
    public final /* synthetic */ int f353188e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(p2 p2Var, int i16) {
        super(0);
        this.f353187d = p2Var;
        this.f353188e = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Context context;
        k9 k9VarWc;
        p2 p2Var = this.f353187d;
        al2 al2VarJ3 = null;
        com.tencent.mm.sdk.platformtools.m2.j(p2Var.f353211e, "[showShareGuideBubble] show now", null);
        int i16 = this.f353188e;
        if (i16 == 2) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_SHARE_BTN_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
        }
        if (i16 == 1) {
            rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LONG_PRESS_SHARE_LAST_GUIDE_INT_SYNC, kc.e());
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LONG_PRESS_SHARE_TIMES_TOTAL_INT_SYNC;
            rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LONG_PRESS_SHARE_TIMES_IN_ONE_DAY_INT_SYNC;
            rg0.j1.u().d().x(y2Var2, Integer.valueOf(r2VarD2.r(y2Var2, 0) + 1));
        }
        u42.g gVar = p2Var.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        if (baseFinderFeed != null) {
            c75.s0 s0Var = gVar.f369890i;
            if (s0Var != null && (context = s0Var.f20431e) != null && (k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context)) != null) {
                al2VarJ3 = ((jz) k9VarWc).J3();
            }
            com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
            LinkedList linkedList = new LinkedList();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedActionType", 87);
            jSONObject.put("feedActionSubType", 521);
            linkedList.add(jSONObject.toString());
            u3Var.b(al2VarJ3, baseFinderFeed, linkedList);
            yc2.r1 r1Var = yc2.r1.f434416a3;
            oh5.l[] lVarArr = new oh5.l[2];
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            lVarArr[0] = new oh5.l("liveid", ah0.v.t(liveInfo != null ? liveInfo.getLong(0) : 0L));
            lVarArr[1] = new oh5.l("feedid", ah0.v.t(baseFinderFeed.getFeedObject().getFeedObject().getId()));
            u3Var.c(al2VarJ3, r1Var, ph5.c1.h(lVarArr));
        }
        return oh5.f0.f319900a;
    }
}
