package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class u1 extends s65.o3 {

    /* renamed from: a */
    public boolean f103279a = true;

    /* renamed from: b */
    public final /* synthetic */ b2 f103280b;

    public u1(b2 b2Var) {
        this.f103280b = b2Var;
    }

    @Override // s65.o3
    public void a(int i16) {
        if (!this.f103279a || i16 <= 0) {
            return;
        }
        this.f103279a = false;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new q1(this.f103280b));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        b2 b2Var = this.f103280b;
        b2Var.getClass();
        b2Var.e();
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        View viewA;
        if (((ArrayList) this.f103280b.e().f102684e.f261755d).size() == 0 && (viewA = this.f103280b.a()) != null) {
            b2 b2Var = this.f103280b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContractNew$ViewCallback$initView$4", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContractNew$ViewCallback$initView$4", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RefreshLoadMoreLayout refreshLoadMoreLayout = b2Var.f100461g;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setVisibility(8);
            }
            View viewFindViewById = viewA.findViewById(R.id.lbi);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContractNew$ViewCallback$initView$4", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContractNew$ViewCallback$initView$4", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        this.f103280b.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new r1(this.f103280b));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x015a  */
    @Override // s65.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(s65.q3 r32) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.u1.e(s65.q3):void");
    }
}
