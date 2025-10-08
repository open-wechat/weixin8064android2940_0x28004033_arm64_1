package y32;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes6.dex */
public final class j implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429175a;

    /* renamed from: b, reason: collision with root package name */
    public final WxRecyclerView f429176b;

    public j(FrameLayout frameLayout, FrameLayout frameLayout2, WxRecyclerView wxRecyclerView) {
        this.f429175a = frameLayout;
        this.f429176b = wxRecyclerView;
    }

    @Override // q5.a
    public View h() {
        return this.f429175a;
    }
}
