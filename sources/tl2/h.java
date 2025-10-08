package tl2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.m7;
import com.tencent.mm.plugin.finder.feed.model.c1;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import oh5.f0;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedFragment f365449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FinderFavFeedFragment finderFavFeedFragment) {
        super(1);
        this.f365449d = finderFavFeedFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderFavFeedFragment finderFavFeedFragment = this.f365449d;
        if (finderFavFeedFragment.l0().f101544g != 0) {
            m7 m7Var = finderFavFeedFragment.f121571v;
            if (m7Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View view = m7Var.f101171s;
            TextView textView = view != null ? (TextView) view.findViewById(R.id.f40666cu2) : null;
            if (textView != null) {
                textView.setText(finderFavFeedFragment.d0().getResources().getString(R.string.cuu, Integer.valueOf(finderFavFeedFragment.l0().f101544g)));
            }
            finderFavFeedFragment.k0(finderFavFeedFragment.l0().f101544g);
        }
        if (!((c1) it).getHasMore()) {
            m7 m7Var2 = finderFavFeedFragment.f121571v;
            if (m7Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            m7Var2.Q();
            finderFavFeedFragment.A = true;
        }
        return f0.f319900a;
    }
}
