package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class c0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f80931a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f80932b;

    public c0(d0 d0Var, Context context, String str) {
        this.f80931a = context;
        this.f80932b = str;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        x3.h(new b0(this));
    }
}
