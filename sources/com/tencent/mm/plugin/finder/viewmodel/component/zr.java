package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class zr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cs f128512d;

    public zr(cs csVar) {
        this.f128512d = csVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f128512d.E3("timeout");
    }
}
