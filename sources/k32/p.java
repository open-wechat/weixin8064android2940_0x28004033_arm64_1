package k32;

import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f286038d;

    public p(RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f286038d = refreshLoadMoreLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f286038d;
        View f200111x = refreshLoadMoreLayout.getF200111x();
        if (f200111x != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/cgi/oplog/FinderModPersonalizedSetting$openPersonalizedSettingLoadMore$1$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/cgi/oplog/FinderModPersonalizedSetting$openPersonalizedSettingLoadMore$1$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        refreshLoadMoreLayout.setTranslationY(0.0f - (refreshLoadMoreLayout.getRefreshHeader() != null ? r1.getMeasuredHeight() : 0));
        refreshLoadMoreLayout.x();
        refreshLoadMoreLayout.J(false);
    }
}
