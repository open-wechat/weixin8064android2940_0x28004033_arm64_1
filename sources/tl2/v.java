package tl2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.jd;
import com.tencent.mm.plugin.finder.feed.model.FinderLikedFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.q3;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment;
import oh5.f0;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikeFeedGridFragment f365472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedLoader f365473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(FinderLikeFeedGridFragment finderLikeFeedGridFragment, FinderLikedFeedLoader finderLikedFeedLoader) {
        super(1);
        this.f365472d = finderLikeFeedGridFragment;
        this.f365473e = finderLikedFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        q3 it = (q3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.f102412a != 0) {
            FinderLikeFeedGridFragment finderLikeFeedGridFragment = this.f365472d;
            jd jdVar = finderLikeFeedGridFragment.f121588v;
            if (jdVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View view = jdVar.f101171s;
            TextView textView = view != null ? (TextView) view.findViewById(R.id.f40666cu2) : null;
            FinderLikedFeedLoader finderLikedFeedLoader = this.f365473e;
            if (textView != null) {
                textView.setText(finderLikeFeedGridFragment.d0().getResources().getString(R.string.cuu, Integer.valueOf(finderLikedFeedLoader.f101615e)));
            }
            finderLikeFeedGridFragment.k0(finderLikedFeedLoader.f101615e);
        }
        return f0.f319900a;
    }
}
