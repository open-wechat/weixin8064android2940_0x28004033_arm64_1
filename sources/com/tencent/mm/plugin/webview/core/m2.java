package com.tencent.mm.plugin.webview.core;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class m2 implements com.tencent.mm.plugin.webview.model.q1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f171860a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f171861b;

    public m2(WeakReference weakController) {
        kotlin.jvm.internal.o.g(weakController, "weakController");
        this.f171860a = weakController;
        this.f171861b = new HashMap();
    }
}
