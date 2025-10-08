package com.tencent.mm.storage;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class t0 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f183785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f183786e;

    public t0(LinkedList linkedList, int i16) {
        this.f183785d = linkedList;
        this.f183786e = i16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizRecycleCardLogic", "recycleReport callback errType = " + i16 + ", errCode=" + i17 + ", size = " + this.f183785d.size() + ", fromScene=" + this.f183786e, null);
        return 0;
    }
}
