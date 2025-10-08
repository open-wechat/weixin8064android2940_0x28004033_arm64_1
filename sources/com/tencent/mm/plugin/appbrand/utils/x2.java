package com.tencent.mm.plugin.appbrand.utils;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class x2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b3 f85361a;

    public x2(b3 b3Var) {
        this.f85361a = b3Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        b3 b3Var = this.f85361a;
        if (str == null || !str.contains("11111")) {
            if (b3Var != null) {
                b3Var.b(str);
            }
        } else if (b3Var != null) {
            b3Var.onSuccess(str);
        }
    }
}
