package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Looper;

/* loaded from: classes3.dex */
public final class me extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(vf vfVar) {
        super(0);
        this.f107434d = vfVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new le(this.f107434d));
        q3Var.setLogging(false);
        return q3Var;
    }
}
