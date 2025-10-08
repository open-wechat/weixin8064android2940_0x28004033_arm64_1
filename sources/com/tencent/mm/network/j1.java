package com.tencent.mm.network;

import com.tencent.mars.mm.MMLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class j1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f67915h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String[] f67916i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int[] f67917j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g1 f67918k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(g1 g1Var, long j16, Object obj, String[] strArr, String[] strArr2, int[] iArr) {
        super(j16, obj);
        this.f67918k = g1Var;
        this.f67915h = strArr;
        this.f67916i = strArr2;
        this.f67917j = iArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        MMLogic.setHostInfo(this.f67915h, this.f67916i, this.f67917j);
        return null;
    }
}
