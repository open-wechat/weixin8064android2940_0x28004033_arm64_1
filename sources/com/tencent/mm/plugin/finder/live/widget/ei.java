package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class ei extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ji f111701d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei(ji jiVar) {
        super(1);
        this.f111701d = jiVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ji jiVar = this.f111701d;
        jiVar.f112206o.setEnabled(zBooleanValue);
        md2.k4 k4Var = md2.k4.f304092a;
        TextView textView = jiVar.f112206o;
        kotlin.jvm.internal.o.f(textView, "access$getOkBtn$p(...)");
        k4Var.X2(textView, zBooleanValue, true);
        return oh5.f0.f319900a;
    }
}
