package l54;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes9.dex */
public final class a implements q5.a {

    /* renamed from: a */
    public final TouchableLayout f296039a;

    /* renamed from: b */
    public final RecyclerView f296040b;

    /* renamed from: c */
    public final TextView f296041c;

    /* renamed from: d */
    public final MMProcessBar f296042d;

    /* renamed from: e */
    public final RefreshLoadMoreLayout f296043e;

    public a(TouchableLayout touchableLayout, RecyclerView recyclerView, TextView textView, MMProcessBar mMProcessBar, RefreshLoadMoreLayout refreshLoadMoreLayout, TouchableLayout touchableLayout2) {
        this.f296039a = touchableLayout;
        this.f296040b = recyclerView;
        this.f296041c = textView;
        this.f296042d = mMProcessBar;
        this.f296043e = refreshLoadMoreLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f296039a;
    }
}
