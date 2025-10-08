package com.tencent.mm.plugin.appbrand.service;

import android.os.Parcelable;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f83507d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Runnable runnable) {
        super(1);
        this.f83507d = runnable;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Parcelable it = (Parcelable) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Runnable runnable = this.f83507d;
        if (runnable != null) {
            runnable.run();
        }
        return oh5.f0.f319900a;
    }
}
