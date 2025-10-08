package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;

/* loaded from: classes2.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f117375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedLoader f117376e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(RecyclerView recyclerView, FinderProfileFeedLoader finderProfileFeedLoader) {
        super(1);
        this.f117375d = recyclerView;
        this.f117376e = finderProfileFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent data = (Intent) obj;
        kotlin.jvm.internal.o.g(data, "data");
        j42.a1.u(this.f117375d, data, this.f117376e, false, null, 12, null);
        return oh5.f0.f319900a;
    }
}
