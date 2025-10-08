package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import android.view.LayoutInflater;
import com.tencent.mm.ui.ad;

@cv4.b
/* loaded from: classes8.dex */
public final class n7 extends bv4.w implements tw4.d0 {
    @Override // tw4.d0
    public LayoutInflater c0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(com.tencent.mm.sdk.platformtools.a3.f181960a).cloneInContext(context);
        kotlin.jvm.internal.o.f(layoutInflaterCloneInContext, "cloneInContext(...)");
        return ad.c(layoutInflaterCloneInContext);
    }
}
