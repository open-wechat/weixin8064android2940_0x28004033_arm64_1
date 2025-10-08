package s65;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352656d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(RefreshLoadMoreLayout refreshLoadMoreLayout) {
        super(0);
        this.f352656d = refreshLoadMoreLayout;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        View viewFindViewById2;
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352656d;
        View refreshHeader = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader != null && (viewFindViewById2 = refreshHeader.findViewById(R.id.m6l)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$setHasTopMoreDelay$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/view/RefreshLoadMoreLayout$setHasTopMoreDelay$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View refreshHeader2 = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader2 != null && (viewFindViewById = refreshHeader2.findViewById(R.id.lr6)) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$setHasTopMoreDelay$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout$setHasTopMoreDelay$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View refreshHeader3 = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(refreshHeader3, arrayList3.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$setHasTopMoreDelay$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            refreshHeader3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(refreshHeader3, "com/tencent/mm/view/RefreshLoadMoreLayout$setHasTopMoreDelay$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        refreshLoadMoreLayout.setHasTopMore(true);
        return oh5.f0.f319900a;
    }
}
