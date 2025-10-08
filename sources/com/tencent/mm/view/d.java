package com.tencent.mm.view;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;
import s65.o3;
import s65.q3;

/* loaded from: classes9.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f200179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f200180e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(RefreshLoadMoreLayout refreshLoadMoreLayout, int i16) {
        super(0);
        this.f200179d = refreshLoadMoreLayout;
        this.f200180e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        View viewFindViewById2;
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f200179d;
        View refreshHeader = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader != null && (viewFindViewById2 = refreshHeader.findViewById(R.id.m6l)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View refreshHeader2 = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader2 != null && (viewFindViewById = refreshHeader2.findViewById(R.id.lr6)) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View refreshHeader3 = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(refreshHeader3, arrayList3.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            refreshHeader3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(refreshHeader3, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q3 q3Var = new q3(-1);
        q3Var.f352595h = this.f200180e;
        refreshLoadMoreLayout.Q = false;
        RefreshLoadMoreLayout.StickTopLoadingLayout stickTopLoadingLayout = refreshLoadMoreLayout.getStickTopLoadingLayout();
        if (stickTopLoadingLayout != null) {
            stickTopLoadingLayout.f200118f = false;
            stickTopLoadingLayout.b();
            o3 o3Var = stickTopLoadingLayout.actionCallback;
            if (o3Var != null) {
                o3Var.e(q3Var);
            }
        }
        o3 actionCallback = refreshLoadMoreLayout.getActionCallback();
        if (actionCallback != null) {
            actionCallback.e(q3Var);
        }
        o3 reportCallback = refreshLoadMoreLayout.getReportCallback();
        if (reportCallback != null) {
            reportCallback.e(q3Var);
        }
        return f0.f319900a;
    }
}
