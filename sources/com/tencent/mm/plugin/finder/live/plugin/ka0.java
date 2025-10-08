package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Looper;

/* loaded from: classes3.dex */
public final class ka0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f107152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka0(za0 za0Var) {
        super(0);
        this.f107152d = za0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new ja0(this.f107152d));
        q3Var.setLogging(false);
        return q3Var;
    }
}
