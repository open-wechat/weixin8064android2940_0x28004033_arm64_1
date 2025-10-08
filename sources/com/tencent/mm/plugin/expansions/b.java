package com.tencent.mm.plugin.expansions;

/* loaded from: classes11.dex */
public class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f94196a;

    public b(f fVar) {
        this.f94196a = fVar;
    }

    @Override // com.tencent.mm.plugin.expansions.e
    public void onSuccess(String str) {
        h0 h0VarC = h0.c();
        f fVar = this.f94196a;
        fVar.f94204e = h0VarC;
        fVar.f94203d.countDown();
    }
}
