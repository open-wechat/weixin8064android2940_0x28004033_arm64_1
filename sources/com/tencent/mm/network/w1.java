package com.tencent.mm.network;

import com.tencent.mars.stn.StnLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class w1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f68033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f68034i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g1 f68035j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(g1 g1Var, long j16, Object obj, String str, String str2) {
        super(j16, obj);
        this.f68035j = g1Var;
        this.f68033h = str;
        this.f68034i = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        StnLogic.setDebugIP(this.f68033h, this.f68034i);
        return null;
    }
}
