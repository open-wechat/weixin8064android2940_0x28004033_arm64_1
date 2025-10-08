package com.tencent.mm.plugin.appbrand.task;

import android.app.Activity;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f83886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(di5.l lVar) {
        super(1);
        this.f83886d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity it = (Activity) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f83886d.invoke("LaunchInBackgroundGuard2");
        return oh5.f0.f319900a;
    }
}
