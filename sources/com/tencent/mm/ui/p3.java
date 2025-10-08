package com.tencent.mm.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class p3 {
    public static void a(Context context, Runnable runnable) {
        tw4.e1.A(context, context.getString(R.string.gq7), "", context.getString(R.string.gq8), context.getString(R.string.sg), new o3(runnable, context), null, R.color.ch);
    }

    public static void b(Context context, Runnable runnable) {
        if (!rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_CONVERSATION_DISMISS_INTRO_BOOLEAN_SYNC, true)) {
            a(context, runnable);
            return;
        }
        tw4.h3 h3Var = new tw4.h3(context);
        h3Var.L.setText(context.getString(R.string.gq_));
        h3Var.M.setText(context.getString(R.string.gq9));
        h3Var.N.setOnClickListener(new n3(h3Var, context, runnable));
        h3Var.A();
    }
}
