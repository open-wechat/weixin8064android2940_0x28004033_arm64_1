package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;

/* loaded from: classes8.dex */
public abstract class u {
    public static final com.tencent.mm.plugin.appbrand.ui.y6 a(Context context) {
        return context instanceof com.tencent.mm.plugin.appbrand.ui.y6 ? com.tencent.mm.plugin.appbrand.ui.y6.b(((com.tencent.mm.plugin.appbrand.ui.y6) context).getBaseContext()) : com.tencent.mm.plugin.appbrand.ui.y6.b(context);
    }

    public static final com.tencent.mm.plugin.appbrand.ui.ha b(Context context, boolean z16) {
        com.tencent.mm.plugin.appbrand.ui.ha haVar;
        kotlin.jvm.internal.o.g(context, "<this>");
        if (context instanceof com.tencent.mm.plugin.appbrand.ui.ha) {
            return (com.tencent.mm.plugin.appbrand.ui.ha) context;
        }
        if (context instanceof AppBrandUI) {
            haVar = ((AppBrandUI) context).o7(z16);
        } else if (context instanceof com.tencent.mm.plugin.appbrand.ui.y6) {
            com.tencent.mm.plugin.appbrand.ui.y6 y6Var = (com.tencent.mm.plugin.appbrand.ui.y6) context;
            if (y6Var.f85120c == null) {
                y6Var.f85120c = new com.tencent.mm.plugin.appbrand.ui.ha(y6Var);
            }
            haVar = y6Var.f85120c;
        } else {
            haVar = new com.tencent.mm.plugin.appbrand.ui.ha(context, com.tencent.mm.plugin.appbrand.ui.ia.a(false));
        }
        kotlin.jvm.internal.o.d(haVar);
        return haVar;
    }
}
