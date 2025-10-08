package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes6.dex */
public final class mr extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f98353e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f98354f;

    /* renamed from: g, reason: collision with root package name */
    public final String f98355g;

    /* renamed from: h, reason: collision with root package name */
    public final String f98356h;

    public mr(int i16, boolean z16, String str, String sdkRequestId) {
        kotlin.jvm.internal.o.g(sdkRequestId, "sdkRequestId");
        this.f98353e = i16;
        this.f98354f = z16;
        this.f98355g = str;
        this.f98356h = sdkRequestId;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dcg;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kj2.d item = (kj2.d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.itemView.setOnClickListener(new lr(this));
    }
}
