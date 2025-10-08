package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class u30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v30 f120483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u30(v30 v30Var) {
        super(0);
        this.f120483d = v30Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strB = this.f120483d.b();
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        return Long.valueOf(com.tencent.mm.sdk.platformtools.z2.b(strB.getBytes()).hashCode());
    }
}
