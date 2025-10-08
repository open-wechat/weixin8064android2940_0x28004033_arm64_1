package com.tencent.mm.plugin.component.editor;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f91208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var) {
        super(1);
        this.f91208d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object tag = it.getTag();
        boolean z16 = tag instanceof op1.b;
        s1 s1Var = this.f91208d;
        if (z16) {
            String string = s1Var.getContext().getString(R.string.by);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (!(tag instanceof op1.g)) {
            return "";
        }
        String string2 = s1Var.getContext().getString(R.string.c0);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }
}
