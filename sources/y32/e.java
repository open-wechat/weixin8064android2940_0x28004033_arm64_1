package y32;

import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class e implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final TouchableLayout f429128a;

    /* renamed from: b, reason: collision with root package name */
    public final WxRecyclerView f429129b;

    public e(TouchableLayout touchableLayout, TouchableLayout touchableLayout2, WxRecyclerView wxRecyclerView) {
        this.f429128a = touchableLayout;
        this.f429129b = wxRecyclerView;
    }

    @Override // q5.a
    public View h() {
        return this.f429128a;
    }
}
