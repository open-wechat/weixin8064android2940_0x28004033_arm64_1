package com.tencent.mm.network;

import com.tencent.mars.magicbox.IPxxLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class h1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f67883h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f67884i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(g1 g1Var, long j16, Object obj, String str) {
        super(j16, obj);
        this.f67884i = g1Var;
        this.f67883h = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        com.tencent.mm.sdk.platformtools.m2.b();
        IPxxLogic.onIPxx(this.f67883h, 0);
        return null;
    }
}
