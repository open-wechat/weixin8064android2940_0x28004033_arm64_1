package com.tencent.mm.plugin.finder.nearby.video;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.ui.MMActivity;
import to2.d1;

/* loaded from: classes2.dex */
public final class r extends jd0 {

    /* renamed from: a */
    public final MMActivity f115278a;

    /* renamed from: b */
    public final int f115279b;

    public r(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f115278a = context;
        this.f115279b = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void f(com.tencent.mm.plugin.finder.nearby.video.r r18, c75.s0 r19, com.tencent.mm.plugin.finder.model.BaseFinderFeed r20) {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.video.r.f(com.tencent.mm.plugin.finder.nearby.video.r, c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s a() {
        return new NearbyVideoStaggeredConfig$getItemConvertFactory$1(this, null);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        return new NearbyVideoStaggeredConfig$getItemConvertFactory$1(this, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public m2 c() {
        return new q();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(this.f115279b, 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        return finderStaggeredGridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((d1) d05.z.f207384a.a(context).a(d1.class)).f366189f;
    }
}
