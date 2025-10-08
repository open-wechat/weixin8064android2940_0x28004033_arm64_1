package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public abstract class gg {
    public static final void a(View view, qb2.fd fdVar) {
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (k4Var.y(context, fdVar)) {
            view.setBackground(view.getContext().getDrawable(R.drawable.a16));
        } else {
            view.setBackground(view.getContext().getDrawable(R.drawable.a1l));
        }
    }
}
