package com.tencent.mm.network;

import com.tencent.mars.mm.MMLogic;
import com.tencent.mm.sdk.platformtools.f8;
import java.util.Map;

/* loaded from: classes11.dex */
public class o1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Map f67976h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f67977i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g1 f67978j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(g1 g1Var, long j16, Object obj, Map map, boolean z16) {
        super(j16, obj);
        this.f67978j = g1Var;
        this.f67976h = map;
        this.f67977i = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        MMLogic.setPayNewDnsDebugHosts(this.f67976h, this.f67977i);
        return null;
    }
}
