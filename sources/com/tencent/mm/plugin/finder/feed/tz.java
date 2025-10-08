package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class tz extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f103269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz(c00 c00Var) {
        super(3);
        this.f103269d = c00Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        c75.s0 holder = (c75.s0) obj;
        BaseFinderFeed item = (BaseFinderFeed) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        s65.a1.h(itemView, new sz(this.f103269d, iIntValue));
        return oh5.f0.f319900a;
    }
}
