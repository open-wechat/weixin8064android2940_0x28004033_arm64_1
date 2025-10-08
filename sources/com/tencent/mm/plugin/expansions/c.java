package com.tencent.mm.plugin.expansions;

/* loaded from: classes11.dex */
public class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f94197a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lz.g f94198b;

    public c(f fVar, lz.g gVar) {
        this.f94197a = fVar;
        this.f94198b = gVar;
    }

    @Override // com.tencent.mm.plugin.expansions.e
    public void onSuccess(String str) {
        h0 h0VarC = h0.c();
        f fVar = this.f94197a;
        fVar.f94204e = h0VarC;
        fVar.f94203d.countDown();
        lz.g gVar = this.f94198b;
        if (gVar != null) {
            gVar.a(Delivery.sBehavior);
        }
    }
}
