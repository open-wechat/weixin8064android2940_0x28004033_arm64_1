package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFavFeedUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFavFeedUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int N6() {
        return 24;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 3;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{com.tencent.mm.plugin.finder.viewmodel.component.zc.class, xo2.f.class});
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        FinderHomeTabFragment finderHomeTabFragment;
        RecyclerView recyclerView;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 10001 && i17 == -1 && intent != null) {
            Iterator it = ((com.tencent.mm.plugin.finder.viewmodel.component.zc) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.zc.class)).M3().iterator();
            while (true) {
                if (!it.hasNext()) {
                    finderHomeTabFragment = null;
                    break;
                }
                finderHomeTabFragment = (FinderHomeTabFragment) it.next();
                if (finderHomeTabFragment.f121580p == 100 && finderHomeTabFragment.isVisible()) {
                    break;
                }
            }
            FinderFavFeedFragment finderFavFeedFragment = finderHomeTabFragment instanceof FinderFavFeedFragment ? (FinderFavFeedFragment) finderHomeTabFragment : null;
            if (finderFavFeedFragment != null) {
                com.tencent.mm.plugin.finder.feed.j7 j7Var = finderFavFeedFragment.f121570u;
                if (j7Var == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                com.tencent.mm.plugin.finder.feed.j1 j1Var = j7Var.f103192f;
                if (j1Var == null || (recyclerView = j1Var.getRecyclerView()) == null) {
                    return;
                }
                j42.a1.t(recyclerView, intent, j7Var.f103191e, true, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        FinderHomeTabFragment activeFragment = ((com.tencent.mm.plugin.finder.viewmodel.component.zc) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.zc.class)).getActiveFragment();
        if (activeFragment.f121580p == 100) {
            FinderFavFeedFragment finderFavFeedFragment = activeFragment instanceof FinderFavFeedFragment ? (FinderFavFeedFragment) activeFragment : null;
            FinderFavFeedLoader finderFavFeedLoaderL0 = finderFavFeedFragment != null ? finderFavFeedFragment.l0() : null;
            if (finderFavFeedLoaderL0 != null) {
                intent.putExtra("INNER_ITEM_COUNT", finderFavFeedLoaderL0.f101544g);
            }
        }
        setResult(-1, intent);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new h2(this));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFavFeedUI)).sd(this, qq1.a.Finder);
    }
}
