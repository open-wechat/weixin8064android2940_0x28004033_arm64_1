package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.text.SpannableString;
import wq4.io2;

/* loaded from: classes.dex */
public final class ql implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final io2 f102990d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f102991e;

    /* renamed from: f, reason: collision with root package name */
    public final SpannableString f102992f;

    public ql(io2 divider) {
        kotlin.jvm.internal.o.g(divider, "divider");
        this.f102990d = divider;
        this.f102991e = oh5.h.a(new pl(this));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = divider.getString(1);
        ((w90.e) xVar).getClass();
        this.f102992f = com.tencent.mm.pluginsdk.ui.span.a0.i(context, string);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof ql)) {
            return -1;
        }
        io2 io2Var = ((ql) obj).f102990d;
        long j16 = io2Var.getLong(3);
        io2 io2Var2 = this.f102990d;
        return (j16 == io2Var2.getLong(3) && io2Var.getInteger(2) == io2Var2.getInteger(2) && kotlin.jvm.internal.o.b(io2Var.getString(1), io2Var2.getString(1))) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return ((Number) ((oh5.n) this.f102991e).getValue()).longValue();
    }

    @Override // c75.c
    public int h() {
        return 2002;
    }

    public String toString() {
        return "ItemId=" + getItemId() + ",ItemType=2002 wordingSpan=" + ((Object) this.f102992f);
    }
}
