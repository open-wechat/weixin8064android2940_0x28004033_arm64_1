package com.tencent.mm.plugin.finder.search;

import org.json.JSONException;
import wq4.dm2;

/* loaded from: classes2.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMixSearchPresenter f118207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zo.p0 f118208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(FinderMixSearchPresenter finderMixSearchPresenter, zo.p0 p0Var) {
        super(1);
        this.f118207d = finderMixSearchPresenter;
        this.f118208e = p0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f118207d.k(fVar != null ? fVar.f66520a : 0, fVar != null ? fVar.f66521b : 0, this.f118208e, fVar != null ? (dm2) fVar.f66523d : null);
        return oh5.f0.f319900a;
    }
}
