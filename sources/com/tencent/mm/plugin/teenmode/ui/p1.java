package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class p1 extends m1 {
    @Override // com.tencent.mm.plugin.teenmode.ui.m1, l44.c
    public String b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = context.getString(R.string.l7b);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.teenmode.ui.m1, l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        Context context2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        if (aVar == null) {
            return;
        }
        LinearLayout linearLayout = aVar.f295742i;
        if (linearLayout == null || (context2 = linearLayout.getContext()) == null) {
            context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context2);
        n(context2, state, aVar, false);
        l(context2, state, aVar, false);
    }
}
