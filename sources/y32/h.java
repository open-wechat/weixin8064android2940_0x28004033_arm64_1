package y32;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes9.dex */
public final class h implements q5.a {

    /* renamed from: a */
    public final TouchableLayout f429155a;

    /* renamed from: b */
    public final RecyclerView f429156b;

    /* renamed from: c */
    public final TextView f429157c;

    /* renamed from: d */
    public final MMProcessBar f429158d;

    /* renamed from: e */
    public final RefreshLoadMoreLayout f429159e;

    public h(TouchableLayout touchableLayout, RecyclerView recyclerView, TextView textView, TouchableLayout touchableLayout2, MMProcessBar mMProcessBar, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f429155a = touchableLayout;
        this.f429156b = recyclerView;
        this.f429157c = textView;
        this.f429158d = mMProcessBar;
        this.f429159e = refreshLoadMoreLayout;
    }

    public static h a(View view) {
        int i16 = R.id.ciw;
        RecyclerView recyclerView = (RecyclerView) q5.b.a(view, R.id.ciw);
        if (recyclerView != null) {
            i16 = R.id.dft;
            TextView textView = (TextView) q5.b.a(view, R.id.dft);
            if (textView != null) {
                TouchableLayout touchableLayout = (TouchableLayout) view;
                i16 = R.id.ilq;
                MMProcessBar mMProcessBar = (MMProcessBar) q5.b.a(view, R.id.ilq);
                if (mMProcessBar != null) {
                    i16 = R.id.m6e;
                    RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(view, R.id.m6e);
                    if (refreshLoadMoreLayout != null) {
                        return new h(touchableLayout, recyclerView, textView, touchableLayout, mMProcessBar, refreshLoadMoreLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429155a;
    }
}
