package com.tencent.mm.plugin.finder.live.view;

import android.os.Looper;

/* loaded from: classes3.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w8 f110331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(w8 w8Var) {
        super(0);
        this.f110331d = w8Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new u8(this.f110331d));
        q3Var.setLogging(false);
        return q3Var;
    }
}
