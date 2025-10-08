package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.z3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final /* synthetic */ class f0 extends kotlin.jvm.internal.m implements di5.l {
    public f0(Object obj) {
        super(1, obj, FinderCommentImageFlowUI.class, "openCommentInputFooter", "openCommentInputFooter(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        sf2.y0 p06 = (sf2.y0) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        FinderCommentImageFlowUI finderCommentImageFlowUI = (FinderCommentImageFlowUI) this.receiver;
        finderCommentImageFlowUI.getClass();
        FinderCommentFooter finderCommentFooter = finderCommentImageFlowUI.f104032z;
        if (finderCommentFooter == null) {
            m2.e("FinderCommentImageFlowUI", "openCommentInputFooter footer is null", null);
        } else {
            finderCommentFooter.setFeedObj(finderCommentImageFlowUI.U6().B3());
            k0 k0Var = new k0(finderCommentFooter, finderCommentImageFlowUI);
            finderCommentFooter.getReplyBtn().setOnClickListener(k0Var);
            finderCommentFooter.getSecondaryReplyBtn().setOnClickListener(k0Var);
            finderCommentFooter.o();
            finderCommentFooter.setFooterMode(0);
            finderCommentFooter.setScene(finderCommentImageFlowUI.U6().f104056f);
            FinderCommentFooter.y(finderCommentFooter, true, false, 2, null);
            View view = finderCommentImageFlowUI.f104031y;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "openCommentInputFooter", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI", "openCommentInputFooter", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            z3 z3Var = finderCommentImageFlowUI.f104028v;
            if (z3Var != null) {
                z3Var.e();
            }
            finderCommentFooter.post(new j0(finderCommentFooter, finderCommentImageFlowUI, p06));
        }
        return oh5.f0.f319900a;
    }
}
