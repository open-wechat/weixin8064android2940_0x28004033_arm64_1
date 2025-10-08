package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class c3 {
    public c3(kotlin.jvm.internal.i iVar) {
    }

    public final e3 a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        View rootView = view.getRootView();
        c3 c3Var = e3.f86164n;
        return (e3) rootView.findViewById(R.id.y8);
    }

    public final e3 b(View view, boolean z16, x81.b bVar) {
        kotlin.jvm.internal.o.g(view, "view");
        e3 e3VarA = a(view);
        if (e3VarA != null) {
            e3VarA.v(z16, bVar);
            return e3VarA;
        }
        g1 g1VarD = g1.d(view);
        if (g1VarD == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.AppBrandSecureKeyboardPanel", "settleKeyboardPanel, rootFrameLayout is null", null);
            return null;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e3 e3Var = new e3(context, z16, bVar);
        g1VarD.a(e3Var, false);
        return e3Var;
    }
}
