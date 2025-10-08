package com.tencent.mm.plugin.appbrand.page;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class i9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f81660e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p9 f81661f;

    public i9(p9 p9Var, String str, ValueCallback valueCallback) {
        this.f81661f = p9Var;
        this.f81659d = str;
        this.f81660e = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81661f.Q0(this.f81659d, this.f81660e);
    }
}
