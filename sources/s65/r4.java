package s65;

import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class r4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f352620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352621e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(int i16, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        super(0);
        this.f352620d = i16;
        this.f352621e = refreshLoadMoreLayout;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[onRequestLoadMore] loadMoreType:");
        int i16 = this.f352620d;
        sb6.append(i16);
        sb6.append(" isShowLoadMoreLoading:");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352621e;
        sb6.append(refreshLoadMoreLayout.isShowLoadMoreLoading);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", sb6.toString(), null);
        androidx.recyclerview.widget.c2 adapter = refreshLoadMoreLayout.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.getItemCount();
        }
        if (refreshLoadMoreLayout.isShowLoadMoreLoading) {
            View view = refreshLoadMoreLayout.f200111x;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onRequestLoadMore$func$1", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/view/RefreshLoadMoreLayout$onRequestLoadMore$func$1", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view2 = refreshLoadMoreLayout.f200111x;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onRequestLoadMore$func$1", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/view/RefreshLoadMoreLayout$onRequestLoadMore$func$1", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        refreshLoadMoreLayout.f200108u = false;
        refreshLoadMoreLayout.f200109v = false;
        o3 actionCallback = refreshLoadMoreLayout.getActionCallback();
        if (actionCallback == null) {
            return null;
        }
        actionCallback.b(i16);
        return oh5.f0.f319900a;
    }
}
