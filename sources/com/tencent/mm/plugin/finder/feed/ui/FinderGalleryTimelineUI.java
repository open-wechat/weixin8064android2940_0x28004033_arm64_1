package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.gallery.FinderGalleryLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.py0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/gallery/FinderGalleryLoader;", "Lcom/tencent/mm/plugin/finder/gallery/t0;", "Lcom/tencent/mm/plugin/finder/gallery/r0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderGalleryTimelineUI extends FinderLoaderFeedUI<FinderGalleryLoader, com.tencent.mm.plugin.finder.gallery.t0, com.tencent.mm.plugin.finder.gallery.r0> {
    public int A;
    public final k4 B = new k4(this);

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.gallery.r0 f103451u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.gallery.t0 f103452v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f103453w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f103454x;

    /* renamed from: y, reason: collision with root package name */
    public FinderGalleryLoader f103455y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f103456z;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderGalleryLoader finderGalleryLoader = this.f103455y;
        if (finderGalleryLoader != null) {
            return finderGalleryLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.gallery.r0 r0Var = this.f103451u;
        if (r0Var != null) {
            return r0Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.gallery.t0 t0Var = this.f103452v;
        if (t0Var != null) {
            return t0Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        this.f103456z = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_GALLERY_TIMELINE_MORE_VIDEO_BOOLEAN_SYNC, false);
        View viewFindViewById = findViewById(R.id.iie);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f103454x = linearLayout;
        if (this.f103456z) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
        com.tencent.mm.plugin.finder.gallery.d.f105525b.a(getIntent());
        int intExtra = getIntent().getIntExtra("BIZ_SCENE", 0);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("EXT_BUFF");
        this.A = getIntent().getIntExtra("TAB_TYPE", 0);
        py0 py0Var = new py0();
        py0Var.set(0, Integer.valueOf(this.A));
        py0Var.set(1, Integer.valueOf(intExtra));
        py0Var.set(2, byteArrayExtra == null ? null : com.tencent.mm.protobuf.g.b(byteArrayExtra));
        com.tencent.mm.plugin.finder.gallery.r0 r0Var = new com.tencent.mm.plugin.finder.gallery.r0(this, this.A);
        this.f103451u = r0Var;
        this.f103452v = new com.tencent.mm.plugin.finder.gallery.t0(this, r0Var, 0, 0);
        FinderGalleryLoader finderGalleryLoader = new FinderGalleryLoader(py0Var, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), true);
        finderGalleryLoader.initFromCache(getIntent());
        finderGalleryLoader.setInitDone(new h4(this, finderGalleryLoader));
        finderGalleryLoader.f105504f = new i4(this);
        this.f103455y = finderGalleryLoader;
        com.tencent.mm.plugin.finder.gallery.t0 t0Var = this.f103452v;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t0Var.getRecyclerView().f(this.B);
        ((WeImageView) findViewById(R.id.f40037aa4)).setIconColor(getResources().getColor(R.color.f36081u4));
        View viewFindViewById2 = findViewById(R.id.opo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f103453w = textView;
        textView.setOnClickListener(new j4(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        com.tencent.mm.plugin.finder.gallery.t0 t0Var = this.f103452v;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (t0Var.getRecyclerView().getLayoutManager() instanceof FinderLinearLayoutManager) {
            com.tencent.mm.plugin.finder.gallery.t0 t0Var2 = this.f103452v;
            if (t0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = t0Var2.getRecyclerView().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
            int iW = ((FinderLinearLayoutManager) layoutManager).w();
            Intent intent = new Intent();
            FinderGalleryLoader finderGalleryLoader = this.f103455y;
            if (finderGalleryLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            Object obj = finderGalleryLoader.getDataList().get(iW);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
            intent.putExtra("SELECT_OBJECT", ((BaseFinderFeed) obj).getFeedObject().getFeedObject().toByteArray());
            intent.putExtra("TAB_TYPE", this.A);
            setResult(-2, intent);
        }
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ajo;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{FinderSpeedControlUIC.class, f73.n.class});
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.gallery.t0 t0Var = this.f103452v;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t0Var.getRecyclerView().U0(this.B);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n5.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.c6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.l6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.e6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.m5.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.g6.class)));
    }
}
