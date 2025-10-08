package s72;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.pa;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k9;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f352898d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(g1 g1Var) {
        super(0);
        this.f352898d = g1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Context context;
        k9 k9VarWc;
        g1 g1Var = this.f352898d;
        al2 al2VarJ3 = null;
        com.tencent.mm.sdk.platformtools.m2.j(g1Var.f352968e, "[showLikeGuideBubble] show now", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LIKE_BTN_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
        u42.g gVar = g1Var.f369882d;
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
            jSONObject.put("feedActionSubType", 531);
            linkedList.add(jSONObject.toString());
            u3Var.b(al2VarJ3, baseFinderFeed, linkedList);
            yc2.r1 r1Var = yc2.r1.Y2;
            oh5.l[] lVarArr = new oh5.l[1];
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            lVarArr[0] = new oh5.l("liveid", ah0.v.t(liveInfo != null ? liveInfo.getLong(0) : 0L));
            u3Var.c(al2VarJ3, r1Var, ph5.c1.h(lVarArr));
        }
        return oh5.f0.f319900a;
    }
}
