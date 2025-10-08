package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class m extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a data) {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public c75.s a(int i16) {
        return new FinderGalleryDefaultConfig$buildItemCoverts$1(this);
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public boolean b() {
        return this instanceof v;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public void c(AppCompatActivity activity, BaseFeedLoader feedLoader, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        Intent intent = new Intent();
        BaseFeedLoader.saveCache$default(feedLoader, intent, i16, null, 4, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        int iG = g();
        a aVar = this.f105526a;
        j0Var.cf(activity, intent, iG, aVar.f105509b, aVar.f105510c, i17);
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public boolean d() {
        return this instanceof y;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public m2 e(int i16) {
        return new l();
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public RecyclerView.LayoutManager f(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(2, 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        return finderStaggeredGridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public int g() {
        return -1;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public void h(MMActivity activity, int i16, int i17, Intent intent, c curActivity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(curActivity, "curActivity");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public void i(MMActivity activity, int i16, BaseFinderFeed feed, List dataList, com.tencent.mm.protobuf.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(dataList, "dataList");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.d
    public void j() {
    }

    public final boolean k() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119126m7).getValue()).p()).intValue() == 1;
    }
}
