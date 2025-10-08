package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class d {

    /* renamed from: b */
    public static final b f105525b = new b(null);

    /* renamed from: a */
    public final a f105526a;

    public d(a data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f105526a = data;
    }

    public abstract c75.s a(int i16);

    public abstract boolean b();

    public abstract void c(AppCompatActivity appCompatActivity, BaseFeedLoader baseFeedLoader, int i16, int i17);

    public abstract boolean d();

    public abstract m2 e(int i16);

    public abstract RecyclerView.LayoutManager f(Context context, int i16);

    public abstract int g();

    public abstract void h(MMActivity mMActivity, int i16, int i17, Intent intent, c cVar);

    public abstract void i(MMActivity mMActivity, int i16, BaseFinderFeed baseFinderFeed, List list, com.tencent.mm.protobuf.g gVar, boolean z16);

    public abstract void j();
}
