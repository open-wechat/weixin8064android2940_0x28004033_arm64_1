package com.tencent.mm.plugin.webview.ui.tools.liteappapi;

import android.content.Context;
import bv4.w;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import tb0.s0;

@cv4.b
/* loaded from: classes.dex */
public final class j extends w implements s0 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f175614d = new HashMap();

    public void aa(Context context) {
        o.g(context, "context");
        this.f175614d.put(Integer.valueOf(context.hashCode()), Boolean.TRUE);
    }
}
