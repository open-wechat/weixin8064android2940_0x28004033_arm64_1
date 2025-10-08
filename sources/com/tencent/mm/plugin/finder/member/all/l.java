package com.tencent.mm.plugin.finder.member.all;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oh5.f0;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f114162d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(1);
        this.f114162d = mVar;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    @Override // di5.l
    public Object invoke(Object obj) {
        q qVar;
        IResponse response = (IResponse) obj;
        kotlin.jvm.internal.o.g(response, "response");
        int pullType = response.getPullType();
        m mVar = this.f114162d;
        if (pullType == 0) {
            List incrementList = response.getIncrementList();
            boolean z16 = (incrementList != null ? incrementList.size() : 0) <= mVar.f114165f.f101643g;
            if (response.getErrCode() == 0 || !z16) {
                q qVar2 = mVar.f114166g;
                if (qVar2 != null) {
                    qVar2.e(z16, mVar.f114168i);
                }
            } else {
                q qVar3 = mVar.f114166g;
                if (qVar3 != null) {
                    View view = qVar3.f114184i;
                    if (view == null) {
                        kotlin.jvm.internal.o.o("emptyLayout");
                        throw null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = qVar3.f114186n;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("retryTip");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = qVar3.f114187o;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("emptyTip");
                        throw null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view4 = qVar3.f114185m;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("progress");
                        throw null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view5 = qVar3.f114184i;
                    if (view5 == null) {
                        kotlin.jvm.internal.o.o("emptyLayout");
                        throw null;
                    }
                    view5.setOnClickListener(new p(qVar3));
                }
            }
        }
        if (!response.getHasMore() && (qVar = mVar.f114166g) != null) {
            qVar.a().E(true);
        }
        mVar.f114168i = response.getHasMore();
        return f0.f319900a;
    }
}
