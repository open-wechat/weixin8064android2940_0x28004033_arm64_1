package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFansListUI f121602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(FinderFansListUI finderFansListUI) {
        super(0);
        this.f121602d = finderFansListUI;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        AppCompatActivity context = this.f121602d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sb6.append(com.tencent.mm.sdk.platformtools.z2.a(np2.c.e(context)));
        sb6.append("_fansList.fp");
        return new cl2.b(sb6.toString());
    }
}
