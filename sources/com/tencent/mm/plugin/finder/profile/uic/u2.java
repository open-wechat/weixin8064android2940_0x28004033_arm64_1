package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.storage.e30;
import java.util.LinkedList;
import wq4.lh4;

/* loaded from: classes2.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lh4 f117370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e30 f117371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h3 f117372f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f117373g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(lh4 lh4Var, e30 e30Var, h3 h3Var, di5.l lVar) {
        super(0);
        this.f117370d = lh4Var;
        this.f117371e = e30Var;
        this.f117372f = h3Var;
        this.f117373g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList list = this.f117370d.getList(1);
        StringBuilder sb6 = new StringBuilder("localId:");
        e30 e30Var = this.f117371e;
        sb6.append(e30Var.field_localId);
        sb6.append(", id:");
        sb6.append(e30Var.field_objectId);
        sb6.append(" is svrFeed");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileDraftUIC", sb6.toString(), null);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        g32.w3 w3Var = new g32.w3(e30Var.field_objectId, e30Var.y0().getObjectNonceId(), 0, 0, "", true, null, null, 0L, null, false, false, null, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
        w3Var.q(this.f117372f.getContext(), "", 500L);
        w3Var.j().K(new t2(c0Var, list, this.f117372f, this.f117373g, this.f117370d));
        return oh5.f0.f319900a;
    }
}
