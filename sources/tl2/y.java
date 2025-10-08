package tl2;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.id;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikeFeedGridFragment f365477d;

    public y(FinderLikeFeedGridFragment finderLikeFeedGridFragment) {
        this.f365477d = finderLikeFeedGridFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws JSONException {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(it, "it");
        FinderLikeFeedGridFragment finderLikeFeedGridFragment = this.f365477d;
        id idVar = finderLikeFeedGridFragment.f121587u;
        if (idVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader = idVar.f103191e;
        FinderFavFeedLoader finderFavFeedLoader = baseFeedLoader instanceof FinderFavFeedLoader ? (FinderFavFeedLoader) baseFeedLoader : null;
        if (finderFavFeedLoader == null || (arrayList = finderFavFeedLoader.f101548n) == null) {
            arrayList = new ArrayList();
        }
        Intent intent = new Intent();
        fz.e(jz.f126821y1, finderLikeFeedGridFragment.d0(), intent, 0L, null, 0, 0, false, 0, 252, null);
        ((j0) n0.c(j0.class)).ic(finderLikeFeedGridFragment.d0(), intent, 1, arrayList);
        return true;
    }
}
