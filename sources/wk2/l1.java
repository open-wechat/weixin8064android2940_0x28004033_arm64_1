package wk2;

import kotlin.Result;
import wq4.kd;
import wq4.oh5;
import wq4.s52;

/* loaded from: classes3.dex */
public final class l1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f392955a;

    public l1(kotlinx.coroutines.q qVar) {
        this.f392955a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5 oh5Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = fVar != null && fVar.f66520a == 0;
        kotlinx.coroutines.q qVar = this.f392955a;
        if (z16 && fVar.f66521b == 0) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, "")));
        } else {
            Boolean bool = Boolean.FALSE;
            kd kdVar = (kd) ((s52) fVar.f66523d).getCustom(0);
            String str = (kdVar == null || (oh5Var = kdVar.f403045e) == null) ? null : oh5Var.f406577d;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(bool, str != null ? str : "")));
        }
        return oh5.f0.f319900a;
    }
}
