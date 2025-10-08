package dz0;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class z7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217549a;

    public z7(kotlin.jvm.internal.h0 h0Var) {
        this.f217549a = h0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66521b;
        kotlin.jvm.internal.h0 h0Var = this.f217549a;
        if (i16 == 0 && fVar.f66520a == 0) {
            vc5.g.c("FinderReportFeatureService", "successfully! size=" + ((LinkedList) h0Var.f292782d).size());
        } else {
            vc5.g.d("FinderReportFeatureService", "fail to report! size=" + ((LinkedList) h0Var.f292782d).size());
        }
        return oh5.f0.f319900a;
    }
}
