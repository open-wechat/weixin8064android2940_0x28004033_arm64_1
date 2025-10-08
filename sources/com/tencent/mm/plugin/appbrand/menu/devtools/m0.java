package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class m0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f80956a;

    public m0(p0 p0Var, Context context) {
        this.f80956a = context;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        x3.h(new l0(this));
    }
}
