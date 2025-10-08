package com.tencent.mm.plugin.webview.luggage;

import android.content.res.Resources;

/* loaded from: classes6.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f172547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f172548e;

    public n1(e0 e0Var, float f16) {
        this.f172548e = e0Var;
        this.f172547d = f16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        this.f172548e.f172155t.setAlpha(this.f172547d);
    }
}
