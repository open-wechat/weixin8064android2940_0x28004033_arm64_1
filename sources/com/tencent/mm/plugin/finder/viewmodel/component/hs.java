package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class hs {
    public hs(kotlin.jvm.internal.i iVar) {
    }

    public final bu a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (bu) zVar.a((AppCompatActivity) context).e(bu.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
