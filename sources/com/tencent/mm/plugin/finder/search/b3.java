package com.tencent.mm.plugin.finder.search;

import org.json.JSONException;
import wq4.dm2;

/* loaded from: classes2.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMixSearchPresenter f118198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zo.p0 f118199e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(FinderMixSearchPresenter finderMixSearchPresenter, zo.p0 p0Var) {
        super(1);
        this.f118198d = finderMixSearchPresenter;
        this.f118199e = p0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f118198d.k(fVar != null ? fVar.f66520a : 0, fVar != null ? fVar.f66521b : 0, this.f118199e, fVar != null ? (dm2) fVar.f66523d : null);
        return oh5.f0.f319900a;
    }
}
