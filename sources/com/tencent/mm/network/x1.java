package com.tencent.mm.network;

import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class x1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g1 f68039h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(g1 g1Var, long j16, Object obj) {
        super(j16, obj);
        this.f68039h = g1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        this.f68039h.f67856f = 0L;
        Mars.onNetworkChange();
        return null;
    }
}
