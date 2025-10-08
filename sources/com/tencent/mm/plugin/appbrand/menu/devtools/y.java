package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class y implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f80983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f80984b;

    public y(w wVar, Context context) {
        this.f80984b = wVar;
        this.f80983a = context;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        x3.h(new x(this));
        this.f80984b.f80974a = true;
    }
}
