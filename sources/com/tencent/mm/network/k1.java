package com.tencent.mm.network;

import com.tencent.mars.mm.MMLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class k1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f67920h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String[] f67921i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int[] f67922j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g1 f67923k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(g1 g1Var, long j16, Object obj, String[] strArr, String[] strArr2, int[] iArr) {
        super(j16, obj);
        this.f67923k = g1Var;
        this.f67920h = strArr;
        this.f67921i = strArr2;
        this.f67922j = iArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        String[] strArr = this.f67920h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "add host size [%d]", Integer.valueOf(strArr.length));
        MMLogic.addHostInfo(strArr, this.f67921i, this.f67922j);
        return null;
    }
}
