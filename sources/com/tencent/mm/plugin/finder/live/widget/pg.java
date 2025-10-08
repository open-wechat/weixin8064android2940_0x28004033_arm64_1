package com.tencent.mm.plugin.finder.live.widget;

import java.util.function.BiConsumer;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class pg implements BiConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ah f112827a;

    public pg(ah ahVar) {
        this.f112827a = ahVar;
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        jo1 gift = (jo1) obj;
        ge2.p view = (ge2.p) obj2;
        kotlin.jvm.internal.o.g(gift, "gift");
        kotlin.jvm.internal.o.g(view, "view");
        String string = gift.getString(0);
        jo1 jo1Var = this.f112827a.A;
        view.setHasSelected(kotlin.jvm.internal.o.b(string, jo1Var != null ? jo1Var.getString(0) : null));
    }
}
