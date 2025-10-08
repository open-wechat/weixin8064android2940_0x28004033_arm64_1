package com.tencent.mm.sdk.platformtools;

/* loaded from: classes6.dex */
public final class g3 implements com.tencent.mm.vfs.b7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f182090a;

    public g3(long j16) {
        this.f182090a = j16;
    }

    @Override // com.tencent.mm.vfs.b7
    public final boolean a(com.tencent.mm.vfs.r6 r6Var, String name) {
        kotlin.jvm.internal.o.g(name, "name");
        return !kotlin.jvm.internal.o.b(name, String.valueOf(this.f182090a));
    }
}
