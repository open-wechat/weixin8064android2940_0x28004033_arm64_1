package s72;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.pa;
import org.json.JSONException;
import pp2.k9;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f353505d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f353506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var, c75.s0 s0Var) {
        super(0);
        this.f353505d = d0Var;
        this.f353506e = s0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        k9 k9VarWc;
        v42.g gVar = (v42.g) this.f353505d.B3(v42.g.class);
        c75.s0 s0Var = this.f353506e;
        if (gVar != null) {
            View itemView = s0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            Intent intent = new Intent();
            intent.putExtra("KEY_FEED_ENTER_CLICK_AREA", 5);
            ((v32.o) gVar).M3(itemView, intent);
        }
        Context context = s0Var.f20431e;
        al2 al2VarJ3 = (context == null || (k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context)) == null) ? null : ((jz) k9VarWc).J3();
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        yc2.q1 q1Var = yc2.q1.f434275a3;
        oh5.l[] lVarArr = new oh5.l[1];
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        u3Var.d(al2VarJ3, q1Var, ph5.c1.h(lVarArr));
        return oh5.f0.f319900a;
    }
}
