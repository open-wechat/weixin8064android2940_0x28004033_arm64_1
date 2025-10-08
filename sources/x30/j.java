package x30;

import d30.h0;
import kotlin.Result;
import wq4.kh6;
import wq4.lh6;

/* loaded from: classes7.dex */
public final class j implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f419717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f419718b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelimage.g f419719c;

    public j(com.tencent.mm.modelbase.f fVar, kotlinx.coroutines.q qVar, com.tencent.mm.modelimage.g gVar) {
        this.f419717a = fVar;
        this.f419718b = qVar;
        this.f419719c = gVar;
    }

    @Override // d30.h0
    public final void a(long j16, int i16, int i17, int i18, String str) {
        com.tencent.mm.modelbase.f fVar = this.f419717a;
        fVar.f66520a = i17;
        fVar.f66521b = i18;
        lh6 lh6Var = new lh6();
        lh6Var.f404072o = j16;
        lh6Var.f404075r = str;
        lh6Var.f404071n = i16;
        kh6 kh6Var = this.f419719c.f66911o;
        lh6Var.f404065e = kh6Var != null ? kh6Var.f403133d : null;
        fVar.f66523d = lh6Var;
        Result.Companion companion = Result.INSTANCE;
        this.f419718b.resumeWith(Result.m311constructorimpl(fVar));
    }
}
