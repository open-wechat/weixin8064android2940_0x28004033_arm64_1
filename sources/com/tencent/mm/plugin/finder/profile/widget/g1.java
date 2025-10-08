package com.tencent.mm.plugin.finder.profile.widget;

import wq4.az1;
import wq4.h40;

/* loaded from: classes2.dex */
public final class g1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f117702a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f117703b;

    public g1(s1 s1Var, String str) {
        this.f117702a = s1Var;
        this.f117703b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h40 h40Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HeaderLiveWidget", "CgiFinderLiveReceiveConcertTicket errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c + ", errType: " + fVar.f66520a, null);
        if (fVar.f66521b == 0 && fVar.f66520a == 0 && (h40Var = (h40) ((az1) fVar.f66523d).getCustom(1)) != null) {
            ah0.v.V(new f1(this.f117702a, h40Var, this.f117703b));
        }
        return oh5.f0.f319900a;
    }
}
