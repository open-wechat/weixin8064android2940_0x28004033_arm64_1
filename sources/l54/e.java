package l54;

import android.view.View;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class e implements q5.a {

    /* renamed from: a */
    public final CoordinatorLayout f296062a;

    /* renamed from: b */
    public final TextView f296063b;

    public e(CoordinatorLayout coordinatorLayout, TextView textView, WxRecyclerView wxRecyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout, CoordinatorLayout coordinatorLayout2) {
        this.f296062a = coordinatorLayout;
        this.f296063b = textView;
    }

    @Override // q5.a
    public View h() {
        return this.f296062a;
    }
}
