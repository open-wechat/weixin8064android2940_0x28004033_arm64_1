package com.tencent.mm.app;

import android.view.View;

/* loaded from: classes11.dex */
public class b6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f50667d;

    /* renamed from: e */
    public final /* synthetic */ c6 f50668e;

    public b6(c6 c6Var, View view) {
        this.f50668e = c6Var;
        this.f50667d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((z5) this.f50668e.f50677d).b(this.f50667d);
    }
}
