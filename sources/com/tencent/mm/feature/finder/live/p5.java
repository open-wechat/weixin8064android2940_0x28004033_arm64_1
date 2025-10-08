package com.tencent.mm.feature.finder.live;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.m11;

/* loaded from: classes.dex */
public final class p5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f63001a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z5 f63002b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63003c;

    public p5(us4.n nVar, z5 z5Var, String str) {
        this.f63001a = nVar;
        this.f63002b = z5Var;
        this.f63003c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        us4.n nVar = this.f63001a;
        if (i16 == 0 && fVar.f66521b == 0) {
            nVar.a((FinderObject) ((m11) fVar.f66523d).getCustom(1));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f63002b.f63178d, "get last object for " + this.f63003c + " failed", null);
            nVar.a(null);
        }
        return oh5.f0.f319900a;
    }
}
