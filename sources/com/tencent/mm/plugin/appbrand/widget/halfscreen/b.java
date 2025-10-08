package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ui.c1;
import com.tencent.mm.plugin.appbrand.utils.m3;
import com.tencent.mm.sdk.platformtools.a3;
import h21.e2;

/* loaded from: classes8.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(e2 mode) {
        kotlin.jvm.internal.o.g(mode, "mode");
        ue.z zVar = ue.y.f372556b;
        if (!(zVar != null ? zVar.e() : false)) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (!m3.b(context)) {
                return false;
            }
        }
        return !c1.Companion.c() && mode == e2.f258156e;
    }
}
