package y32;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class p implements q5.a {

    /* renamed from: a */
    public final TouchableLayout f429278a;

    /* renamed from: b */
    public final TouchableLayout f429279b;

    public p(TouchableLayout touchableLayout, ListView listView, LinearLayout linearLayout, CoordinatorLayout coordinatorLayout, TextView textView, RecyclerView recyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout, TextView textView2, ListView listView2, TouchableLayout touchableLayout2) {
        this.f429278a = touchableLayout;
        this.f429279b = touchableLayout2;
    }

    @Override // q5.a
    public View h() {
        return this.f429278a;
    }
}
