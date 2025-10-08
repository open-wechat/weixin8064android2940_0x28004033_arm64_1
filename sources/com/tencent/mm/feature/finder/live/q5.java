package com.tencent.mm.feature.finder.live;

import kotlin.Result;
import wq4.l51;
import wq4.s52;

/* loaded from: classes.dex */
public final class q5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f63010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z5 f63011b;

    public q5(kotlinx.coroutines.q qVar, z5 z5Var) {
        this.f63010a = qVar;
        this.f63011b = z5Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = fVar != null && fVar.f66520a == 0;
        kotlinx.coroutines.q qVar = this.f63010a;
        l51 l51Var = null;
        if (z16 && fVar.f66521b == 0) {
            l51 l51Var2 = new l51();
            s52 s52Var = (s52) fVar.f66523d;
            byte[] bArrG = (s52Var == null || (byteString = s52Var.getByteString(1)) == null) ? null : byteString.g();
            if (bArrG != null) {
                try {
                    l51Var2.parseFrom(bArrG);
                    l51Var = l51Var2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(l51Var));
        } else {
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
            com.tencent.mm.sdk.platformtools.m2.e(this.f63011b.f63178d, "FinderGetWindowProductProfileCardInfo Request Fail!", null);
        }
        return oh5.f0.f319900a;
    }
}
