package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.hl4;

/* loaded from: classes.dex */
public final class j50 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f112172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j50(Context context) {
        super(0);
        this.f112172d = context;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        hl4 hl4Var = hl4.Auto;
        Context context = this.f112172d;
        String string = context.getString(R.string.f47610m91);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.f47611m92);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        linkedList.add(new i50(hl4Var, string, string2));
        hl4 hl4Var2 = hl4.Manual;
        String string3 = context.getString(R.string.f47614m95);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String string4 = context.getString(R.string.m96);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        linkedList.add(new i50(hl4Var2, string3, string4));
        return linkedList;
    }
}
