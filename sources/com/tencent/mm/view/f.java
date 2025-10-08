package com.tencent.mm.view;

import android.view.View;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;
import s65.o3;

/* loaded from: classes9.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f200241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f200242e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f200243f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l75.a f200244g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16, int i16, l75.a aVar) {
        super(0);
        this.f200241d = refreshLoadMoreLayout;
        this.f200242e = z16;
        this.f200243f = i16;
        this.f200244g = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.RLMoreLayout", "[onRequestRefresh]", null);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f200241d;
        refreshLoadMoreLayout.setRefreshing(true);
        c2 adapter = refreshLoadMoreLayout.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.getItemCount();
        }
        View refreshHeader = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(refreshHeader, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onRequestRefresh$func$1", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            refreshHeader.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(refreshHeader, "com/tencent/mm/view/RefreshLoadMoreLayout$onRequestRefresh$func$1", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        refreshLoadMoreLayout.f200108u = false;
        refreshLoadMoreLayout.f200109v = false;
        StringBuilder sb6 = new StringBuilder("[onRequestRefresh], stickTopLoadingLayout is null? ");
        sb6.append(refreshLoadMoreLayout.getStickTopLoadingLayout() == null);
        sb6.append(", hash:");
        o3 actionCallback = refreshLoadMoreLayout.getActionCallback();
        sb6.append(actionCallback != null ? Integer.valueOf(actionCallback.hashCode()) : null);
        m2.j("MicroMsg.RLMoreLayout", sb6.toString(), null);
        RefreshLoadMoreLayout.StickTopLoadingLayout stickTopLoadingLayout = refreshLoadMoreLayout.getStickTopLoadingLayout();
        boolean z16 = this.f200242e;
        if (stickTopLoadingLayout != null) {
            MMProcessBar mMProcessBar = stickTopLoadingLayout.progressBar;
            if (z16) {
                stickTopLoadingLayout.f200118f = true;
                mMProcessBar.setVisibility(4);
                mMProcessBar.e();
            } else {
                stickTopLoadingLayout.a(stickTopLoadingLayout.topLoadingOffsetLimit);
                stickTopLoadingLayout.f200118f = true;
                mMProcessBar.setAlpha(1.0f);
                mMProcessBar.setVisibility(0);
                mMProcessBar.d();
            }
            m2.j("MicroMsg.RLMoreLayout", "onRefreshing isHideLoading = " + z16, null);
            o3 o3Var = stickTopLoadingLayout.actionCallback;
            if (o3Var != null) {
                o3Var.d(0, null, z16);
            }
        }
        o3 actionCallback2 = refreshLoadMoreLayout.getActionCallback();
        l75.a aVar = this.f200244g;
        int i16 = this.f200243f;
        if (actionCallback2 != null) {
            actionCallback2.d(i16, aVar, z16);
        }
        o3 reportCallback = refreshLoadMoreLayout.getReportCallback();
        if (reportCallback == null) {
            return null;
        }
        reportCallback.d(i16, aVar, z16);
        return f0.f319900a;
    }
}
