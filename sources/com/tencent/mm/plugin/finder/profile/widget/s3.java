package com.tencent.mm.plugin.finder.profile.widget;

import wq4.az1;
import wq4.h40;

/* loaded from: classes3.dex */
public final class s3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b4 f117876a;

    public s3(b4 b4Var) {
        this.f117876a = b4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h40 h40Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", "CgiFinderLiveReceiveConcertTicket errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c + ", errType: " + fVar.f66520a, null);
        if (fVar.f66521b == 0 && fVar.f66520a == 0 && (h40Var = (h40) ((az1) fVar.f66523d).getCustom(1)) != null) {
            ah0.v.V(new r3(this.f117876a, h40Var));
        }
        return oh5.f0.f319900a;
    }
}
