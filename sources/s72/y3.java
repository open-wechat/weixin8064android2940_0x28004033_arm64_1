package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import nt0.kc;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class y3 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ c4 f353497a;

    public y3(c4 c4Var) {
        this.f353497a = c4Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(view, "view");
        c4 c4Var = this.f353497a;
        v42.e eVar = (v42.e) c4Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        if (z16) {
            c4Var.f352851r = kc.c();
            com.tencent.mm.sdk.platformtools.m2.j(c4Var.f352841e, "lottery anim exposed " + c4Var.f352851r, null);
            return;
        }
        long jC = kc.c() - c4Var.f352851r;
        com.tencent.mm.sdk.platformtools.m2.j(c4Var.f352841e, "lottery anim expose duration " + jC, null);
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        yc2.r1 r1Var = yc2.r1.C2;
        oh5.l[] lVarArr = new oh5.l[3];
        BaseFinderFeed baseFinderFeed = c4Var.f369882d.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        lVarArr[1] = new oh5.l("exp_time", String.valueOf(jC));
        lVarArr[2] = new oh5.l("lottery_id", String.valueOf(c4Var.f352847n));
        u3Var.c(al2VarQ3, r1Var, ph5.c1.h(lVarArr));
        c4Var.f352847n = null;
    }
}
