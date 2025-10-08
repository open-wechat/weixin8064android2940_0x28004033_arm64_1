package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import wq4.s92;

/* loaded from: classes2.dex */
public final class gg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostTextModifyView f124250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg(FinderPostTextModifyView finderPostTextModifyView) {
        super(0);
        this.f124250d = finderPostTextModifyView;
    }

    @Override // di5.a
    public Object invoke() {
        s92 s92Var;
        k12.b bVar = k12.b.f285577e;
        Context context = this.f124250d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int integer = 0;
        q12.b bVarT = k12.a.T(bVar, np2.c.e(context), false, 2, null);
        if (bVarT != null && (s92Var = (s92) bVarT.D0().getCustom(50)) != null) {
            integer = s92Var.getInteger(0);
        }
        if (integer <= 0) {
            integer = 10;
        }
        return Integer.valueOf(integer * 2);
    }
}
