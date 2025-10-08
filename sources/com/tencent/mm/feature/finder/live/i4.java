package com.tencent.mm.feature.finder.live;

import java.util.LinkedList;
import wq4.vq0;

/* loaded from: classes.dex */
public final class i4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f62906b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.r f62907c;

    public i4(String str, String str2, di5.r rVar) {
        this.f62905a = str;
        this.f62906b = str2;
        this.f62907c = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        vq0 vq0Var;
        LinkedList list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("loadMicInfos errType:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(" errCode:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(" encryptedId:");
        sb6.append(this.f62905a);
        sb6.append(" nonceId:");
        sb6.append(this.f62906b);
        sb6.append(" result:");
        sb6.append((fVar == null || (vq0Var = (vq0) fVar.f66523d) == null || (list = vq0Var.getList(1)) == null) ? null : Integer.valueOf(list.size()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        Integer numValueOf = Integer.valueOf(fVar != null ? fVar.f66520a : 0);
        Integer numValueOf2 = Integer.valueOf(fVar != null ? fVar.f66521b : 0);
        String str = fVar != null ? fVar.f66522c : null;
        if (str == null) {
            str = "";
        }
        this.f62907c.E(numValueOf, numValueOf2, str, fVar != null ? (vq0) fVar.f66523d : null);
        return oh5.f0.f319900a;
    }
}
