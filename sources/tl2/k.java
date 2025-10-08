package tl2;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.j7;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedFragment f365453d;

    public k(FinderFavFeedFragment finderFavFeedFragment) {
        this.f365453d = finderFavFeedFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws JSONException {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(it, "it");
        FinderFavFeedFragment finderFavFeedFragment = this.f365453d;
        j7 j7Var = finderFavFeedFragment.f121570u;
        if (j7Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader = j7Var.f103191e;
        FinderFavFeedLoader finderFavFeedLoader = baseFeedLoader instanceof FinderFavFeedLoader ? (FinderFavFeedLoader) baseFeedLoader : null;
        if (finderFavFeedLoader == null || (arrayList = finderFavFeedLoader.f101548n) == null) {
            arrayList = new ArrayList();
        }
        Intent intent = new Intent();
        fz.e(jz.f126821y1, finderFavFeedFragment.d0(), intent, 0L, null, 0, 0, false, 0, 252, null);
        ((j0) n0.c(j0.class)).ic(finderFavFeedFragment.d0(), intent, 2, arrayList);
        return true;
    }
}
