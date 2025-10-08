package com.tencent.mm.network;

import com.tencent.mars.magicbox.IPxxLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class n1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f67972h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f67973i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(g1 g1Var, long j16, Integer num, int i16) {
        super(j16, num);
        this.f67973i = g1Var;
        this.f67972h = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        int i16 = this.f67972h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "[+] Cancel upload log %s, ret = %s", Integer.valueOf(i16), Boolean.valueOf(IPxxLogic.cancelUpload(i16)));
        return 0;
    }
}
