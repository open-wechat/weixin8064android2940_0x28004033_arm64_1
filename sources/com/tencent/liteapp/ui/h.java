package com.tencent.liteapp.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class h implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f27681d;

    public h(j jVar) {
        this.f27681d = jVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        j jVar = this.f27681d;
        if (jVar.f27692c != null) {
            j.b(jVar);
        }
    }
}
