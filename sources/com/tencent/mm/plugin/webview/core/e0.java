package com.tencent.mm.plugin.webview.core;

import java.util.Iterator;

/* loaded from: classes6.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f171791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f171792f;

    public e0(q0 q0Var, int i16, String str) {
        this.f171790d = q0Var;
        this.f171791e = i16;
        this.f171792f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f171790d.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).c(this.f171791e, this.f171792f);
        }
    }
}
