package l54;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes9.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final TouchableLayout f296051a;

    /* renamed from: b, reason: collision with root package name */
    public final RecyclerView f296052b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f296053c;

    /* renamed from: d, reason: collision with root package name */
    public final MMProcessBar f296054d;

    /* renamed from: e, reason: collision with root package name */
    public final RefreshLoadMoreLayout f296055e;

    public c(TouchableLayout touchableLayout, RecyclerView recyclerView, TextView textView, MMProcessBar mMProcessBar, RefreshLoadMoreLayout refreshLoadMoreLayout, TouchableLayout touchableLayout2) {
        this.f296051a = touchableLayout;
        this.f296052b = recyclerView;
        this.f296053c = textView;
        this.f296054d = mMProcessBar;
        this.f296055e = refreshLoadMoreLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f296051a;
    }
}
