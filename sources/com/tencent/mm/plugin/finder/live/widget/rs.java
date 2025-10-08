package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;

/* loaded from: classes.dex */
public final class rs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f113080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f113081e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs(zs zsVar, Context context) {
        super(0);
        this.f113080d = zsVar;
        this.f113081e = context;
    }

    @Override // di5.a
    public Object invoke() {
        return new qs(this.f113080d, this.f113081e);
    }
}
