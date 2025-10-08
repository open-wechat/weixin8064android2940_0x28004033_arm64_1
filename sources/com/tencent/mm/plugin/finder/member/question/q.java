package com.tencent.mm.plugin.finder.member.question;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oh5.f0;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s f114418d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar) {
        super(1);
        this.f114418d = sVar;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    @Override // di5.l
    public Object invoke(Object obj) {
        w wVar;
        IResponse response = (IResponse) obj;
        kotlin.jvm.internal.o.g(response, "response");
        int pullType = response.getPullType();
        s sVar = this.f114418d;
        if (pullType == 0) {
            List incrementList = response.getIncrementList();
            boolean z16 = (incrementList != null ? incrementList.size() : 0) <= sVar.f114422f.f101656h;
            if (response.getErrCode() == 0 || !z16) {
                w wVar2 = sVar.f114423g;
                if (wVar2 != null) {
                    wVar2.f(z16, sVar.f114426m);
                }
            } else {
                w wVar3 = sVar.f114423g;
                if (wVar3 != null) {
                    View view = wVar3.f114452m;
                    if (view == null) {
                        kotlin.jvm.internal.o.o("emptyLayout");
                        throw null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = wVar3.f114454o;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("retryTip");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = wVar3.f114455p;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("emptyTip");
                        throw null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view4 = wVar3.f114453n;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("progress");
                        throw null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/question/FinderMemberQAViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view5 = wVar3.f114452m;
                    if (view5 == null) {
                        kotlin.jvm.internal.o.o("emptyLayout");
                        throw null;
                    }
                    view5.setOnClickListener(new v(wVar3));
                }
            }
        }
        if (!response.getHasMore() && (wVar = sVar.f114423g) != null) {
            wVar.a().E(true);
        }
        sVar.f114426m = response.getHasMore();
        return f0.f319900a;
    }
}
