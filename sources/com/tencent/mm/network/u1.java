package com.tencent.mm.network;

import com.tencent.mars.Mars;
import com.tencent.mars.mm.MMLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class u1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f68008h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f68009i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f68010j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f68011k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g1 f68012l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(g1 g1Var, long j16, Object obj, String str, String str2, String str3, String str4) {
        super(j16, obj);
        this.f68012l = g1Var;
        this.f68008h = str;
        this.f68009i = str2;
        this.f68010j = str3;
        this.f68011k = str4;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        MMLogic.setDebugIP(this.f68008h, this.f68009i, this.f68010j, this.f68011k);
        Mars.onNetworkChange();
        return null;
    }
}
