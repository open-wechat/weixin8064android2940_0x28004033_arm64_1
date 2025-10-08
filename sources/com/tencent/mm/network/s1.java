package com.tencent.mm.network;

import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class s1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f67995h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f67996i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(g1 g1Var, long j16, Object obj, boolean z16) {
        super(j16, obj);
        this.f67996i = g1Var;
        this.f67995h = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        boolean z16 = this.f67995h;
        Mars.onForeground(z16);
        nu0.b.e(z16);
        vs4.c.f385905a = z16;
        return null;
    }
}
