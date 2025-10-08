package com.tencent.mm.network;

import com.tencent.mars.mm.MMLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class v1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f68025h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f68026i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g1 f68027j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(g1 g1Var, long j16, Object obj, String str, String str2) {
        super(j16, obj);
        this.f68027j = g1Var;
        this.f68025h = str;
        this.f68026i = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        MMLogic.setNewDnsDebugHost(this.f68025h, this.f68026i);
        return null;
    }
}
