package com.tencent.mm.plugin.finder.live.plugin;

import wq4.az1;

/* loaded from: classes3.dex */
public final class tz implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ i00 f108476a;

    /* renamed from: b */
    public final /* synthetic */ String f108477b;

    public tz(i00 i00Var, String str) {
        this.f108476a = i00Var;
        this.f108477b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        wq4.h40 h40Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        i00 i00Var = this.f108476a;
        com.tencent.mm.sdk.platformtools.m2.j(i00Var.f106932i, "CgiFinderLiveReceiveConcertTicket errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c + ", errType: " + fVar.f66520a, null);
        if (fVar.f66521b == 0 && fVar.f66520a == 0 && (h40Var = (wq4.h40) ((az1) fVar.f66523d).getCustom(1)) != null) {
            ah0.v.V(new sz(i00Var, h40Var, this.f108477b));
        }
        return oh5.f0.f319900a;
    }
}
