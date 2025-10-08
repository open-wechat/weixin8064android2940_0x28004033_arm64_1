package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public abstract class b implements n0, o0 {

    /* renamed from: d */
    public final c75.s0 f97405d;

    /* renamed from: e */
    public final BaseFinderFeed f97406e;

    /* renamed from: f */
    public final BaseFinderColumnCardLayoutHelper$FeedChangeListener f97407f;

    public b(c75.s0 holder, BaseFinderFeed currentItem) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(currentItem, "currentItem");
        this.f97405d = holder;
        this.f97406e = currentItem;
        this.f97407f = new BaseFinderColumnCardLayoutHelper$FeedChangeListener(new WeakReference(this));
    }

    @Override // com.tencent.mm.plugin.finder.convert.n0
    public void a() {
        BaseFinderColumnCardLayoutHelper$FeedChangeListener baseFinderColumnCardLayoutHelper$FeedChangeListener = this.f97407f;
        if (!(baseFinderColumnCardLayoutHelper$FeedChangeListener instanceof BaseFinderColumnCardLayoutHelper$FeedChangeListener)) {
            baseFinderColumnCardLayoutHelper$FeedChangeListener = null;
        }
        if (baseFinderColumnCardLayoutHelper$FeedChangeListener != null) {
            baseFinderColumnCardLayoutHelper$FeedChangeListener.dead();
            baseFinderColumnCardLayoutHelper$FeedChangeListener.f97305d.clear();
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.o0
    public abstract void b();
}
