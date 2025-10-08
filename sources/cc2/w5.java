package cc2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import pp2.qa;

/* loaded from: classes.dex */
public final class w5 extends dc2.c {

    /* renamed from: h */
    public final String f22753h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22753h = "assistant.more.morefunction.gift";
    }

    @Override // dc2.e
    public String g() {
        return this.f22753h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        md2.k4 k4Var = md2.k4.f304092a;
        p8 p8Var = this.f209953a;
        return !k4Var.P1(p8Var.f22517b) && ((zd2.v0) p8Var.c(zd2.v0.class)).f444145f3;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        boolean zA4 = ((zd2.v0) p8Var.c(zd2.v0.class)).a4();
        View viewFindViewById = view.findViewById(R.id.hxv);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantRewardOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AssistantRewardOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.ntm, zA4);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new r5(p8Var), new v5(this, p8Var, view, null));
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, zA4 ? yc2.r1.f434414J : yc2.r1.I, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.m2p);
    }
}
