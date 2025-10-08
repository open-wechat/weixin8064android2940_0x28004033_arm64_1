package com.tencent.mm.plugin.finder.storage;

import android.content.Context;

/* loaded from: classes.dex */
public final class b8 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public static final b8 f119389a = new b8();

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            if (str == null) {
                str = "";
            }
            try {
                pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((dz0.w6) f5Var).cb(context, null, str, false, null);
            } catch (Exception e16) {
                tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u62a5\u9519\u4e86\uff1a" + e16.getMessage(), 0).show();
            }
        }
    }
}
