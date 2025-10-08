package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public abstract class f70 extends jd0 {

    /* renamed from: a */
    public final int f119646a;

    /* renamed from: b */
    public final BaseFinderFeedLoader f119647b;

    /* renamed from: c */
    public final boolean f119648c;

    /* renamed from: d */
    public final String f119649d;

    public f70(int i16, BaseFinderFeedLoader baseFinderFeedLoader, boolean z16, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f119646a = i16;
        this.f119647b = baseFinderFeedLoader;
        this.f119648c = z16;
        this.f119649d = username;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.m2 c() {
        return new d70();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, this.f119646a);
        gridLayoutManager.B = new e70();
        gridLayoutManager.setItemPrefetchEnabled(true);
        return gridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((to2.d1) d05.z.f207384a.a(context).a(to2.d1.class)).f366191h;
    }
}
