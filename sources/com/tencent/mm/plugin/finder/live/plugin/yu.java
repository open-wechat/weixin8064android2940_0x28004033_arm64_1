package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Looper;

/* loaded from: classes3.dex */
public final class yu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ av f109170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu(av avVar) {
        super(0);
        this.f109170d = avVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), this.f109170d.T, true);
        e4Var.setLogging(false);
        return e4Var;
    }
}
