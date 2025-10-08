package jw2;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes9.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final TouchableLayout f284443a;

    /* renamed from: b, reason: collision with root package name */
    public final TouchableLayout f284444b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f284445c;

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f284446d;

    /* renamed from: e, reason: collision with root package name */
    public final RefreshLoadMoreLayout f284447e;

    public c(TouchableLayout touchableLayout, TouchableLayout touchableLayout2, FrameLayout frameLayout, RecyclerView recyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f284443a = touchableLayout;
        this.f284444b = touchableLayout2;
        this.f284445c = frameLayout;
        this.f284446d = recyclerView;
        this.f284447e = refreshLoadMoreLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f284443a;
    }
}
