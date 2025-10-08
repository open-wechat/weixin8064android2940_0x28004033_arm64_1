package cc2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import pp2.qa;
import y62.me;

/* loaded from: classes.dex */
public final class t4 extends dc2.c {

    /* renamed from: h */
    public final String f22655h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22655h = "assistant.more.commentmanage.comment";
    }

    @Override // dc2.e
    public String g() {
        return this.f22655h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return !md2.k4.f304092a.J1(this.f209953a.f22517b);
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        boolean z16;
        md2.k4 k4Var;
        boolean z17;
        tb2.e eVar;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        View viewFindViewById = view.findViewById(R.id.hw3);
        md2.k4 k4Var2 = md2.k4.f304092a;
        tb2.e eVar2 = p8Var.f22517b;
        boolean zH1 = k4Var2.H1(eVar2);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.tbw);
        View viewFindViewById3 = view.findViewById(R.id.stg);
        boolean z18 = (k() && k4Var2.L1(this.f209953a.f22517b, (me) p8Var.e(me.class))) ? false : true;
        me meVar = (me) p8Var.e(me.class);
        boolean z19 = !(meVar != null ? meVar.f431259s : false);
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.nte, zH1);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            z16 = zH1;
            z17 = z19;
            eVar = eVar2;
            k4Var = k4Var2;
            loadingSwitchBtnG.g(x0VarH, new m4(p8Var), new o4(this, viewFindViewById2, z18, p8Var, null));
        } else {
            z16 = zH1;
            k4Var = k4Var2;
            z17 = z19;
            eVar = eVar2;
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, z16 ? yc2.r1.F : yc2.r1.E, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        boolean zQ1 = k4Var.Q1(eVar);
        LoadingSwitchBtn loadingSwitchBtnG2 = p8Var.g(view, R.id.stf, zQ1);
        int i16 = (z16 && z18) ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        boolean z26 = z17;
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "enableEmojiComment:" + zQ1 + ", isEnableEmojiSwitch:" + z18, null);
        kotlinx.coroutines.x0 x0VarH2 = h();
        if (x0VarH2 != null) {
            loadingSwitchBtnG2.g(x0VarH2, new p4(p8Var), new r4(p8Var, null));
            loadingSwitchBtnG2.setEnabled(z26);
            if (z26) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setOnClickListener(null);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setOnClickListener(new s4(view));
        }
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.c7r);
    }
}
