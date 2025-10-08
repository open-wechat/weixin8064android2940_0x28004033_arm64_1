package com.tencent.mm.plugin.finder.live.plugin;

import android.webkit.ValueCallback;

/* loaded from: classes3.dex */
public final class d70 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final d70 f106345a = new d70();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        num.intValue();
    }
}
