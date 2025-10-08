package rk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMixSearchFeedFragment f346760d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderMixSearchFeedFragment finderMixSearchFeedFragment) {
        super(0);
        this.f346760d = finderMixSearchFeedFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f346760d.getView();
        kotlin.jvm.internal.o.d(view);
        return (FinderRefreshLayout) view.findViewById(R.id.m6e);
    }
}
