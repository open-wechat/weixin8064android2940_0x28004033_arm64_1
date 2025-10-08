package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class x4 implements com.tencent.mm.plugin.finder.view.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f105187a;

    public x4(b7 b7Var) {
        this.f105187a = b7Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.i0
    public void a(sf2.y0 commentItem) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        this.f105187a.A(commentItem);
    }

    @Override // com.tencent.mm.plugin.finder.view.i0
    public void b(sf2.y0 commentItem) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        b7 b7Var = this.f105187a;
        tw4.e1.n(b7Var.f100473d, R.string.eyd, 0, new p3(b7Var, commentItem), null);
    }

    @Override // com.tencent.mm.plugin.finder.view.i0
    public void c(sf2.y0 commentItem) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        b7 b7Var = this.f105187a;
        BaseFinderFeed baseFinderFeed = b7Var.f100480m;
        if (baseFinderFeed != null) {
            b7Var.B0(baseFinderFeed, commentItem.getItemId(), commentItem);
        } else {
            kotlin.jvm.internal.o.o("finderFeed");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.i0
    public void d(sf2.y0 commentItem, boolean z16) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        this.f105187a.E0(commentItem, z16);
    }

    @Override // com.tencent.mm.plugin.finder.view.i0
    public void e(sf2.y0 commentItem, boolean z16) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        this.f105187a.x(commentItem, z16);
    }

    @Override // com.tencent.mm.plugin.finder.view.i0
    public void f(sf2.y0 commentItem, boolean z16) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        this.f105187a.z0(commentItem, z16);
    }
}
