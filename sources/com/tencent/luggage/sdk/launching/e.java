package com.tencent.luggage.sdk.launching;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f29127d;

    /* renamed from: e */
    public final /* synthetic */ OnWXAppResultXPCMessage f29128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, OnWXAppResultXPCMessage onWXAppResultXPCMessage) {
        super(0);
        this.f29127d = fVar;
        this.f29128e = onWXAppResultXPCMessage;
    }

    @Override // di5.a
    public Object invoke() {
        return (IPCVoid) com.tencent.mm.ipcinvoker.f.b(this.f29127d.f29130f, this.f29128e, d.f29126a);
    }
}
