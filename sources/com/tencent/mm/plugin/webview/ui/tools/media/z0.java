package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class z0 {
    public z0(kotlin.jvm.internal.i iVar) {
    }

    public final b1 a() {
        if (b1.f175688l == null) {
            synchronized (b1.class) {
                if (b1.f175688l == null) {
                    Context context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    b1 b1Var = new b1(context, null);
                    b1.f175688l = b1Var;
                    IListener iListener = b1Var.f175694f;
                    if (iListener != null) {
                        iListener.alive();
                    }
                }
            }
        }
        return b1.f175688l;
    }
}
