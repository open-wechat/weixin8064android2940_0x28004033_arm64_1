package rk2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMixSearchFeedFragment f346759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FinderMixSearchFeedFragment finderMixSearchFeedFragment) {
        super(0);
        this.f346759d = finderMixSearchFeedFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderMixSearchFeedFragment.A;
        RecyclerView recyclerView = this.f346759d.e0().getRecyclerView();
        kotlin.jvm.internal.o.d(recyclerView);
        return recyclerView;
    }
}
