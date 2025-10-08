package com.tencent.mm.modelbase;

/* loaded from: classes7.dex */
public class CgiLifecycleObserver implements androidx.lifecycle.x {

    /* renamed from: d, reason: collision with root package name */
    public final i f66475d;

    public CgiLifecycleObserver(i iVar) {
        this.f66475d = iVar;
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public void onDestroy() {
        this.f66475d.dead();
    }
}
