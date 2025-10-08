package v52;

import nt0.kc;
import pp2.y6;
import wq4.ap0;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class j3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f378519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f378520b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b5 f378521c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f378522d;

    public j3(String str, String str2, b5 b5Var, b5 b5Var2) {
        this.f378519a = str;
        this.f378520b = str2;
        this.f378521c = b5Var;
        this.f378522d = b5Var2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        rv1 rv1Var = (rv1) ((ap0) fVar.f66523d).getCustom(1);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0 && rv1Var != null) {
            j1 j1Var = (j1) ((y6) bv4.n0.c(y6.class));
            j1Var.getClass();
            String username = this.f378519a;
            kotlin.jvm.internal.o.g(username, "username");
            String noticeId = this.f378520b;
            kotlin.jvm.internal.o.g(noticeId, "noticeId");
            j1Var.f378517e.put(new h1(username, noticeId), new i1(rv1Var, kc.e()));
            b5 b5Var = this.f378521c;
            if (b5Var != null) {
                b5Var.a(Boolean.valueOf(rv1Var.getInteger(1) == 0));
                return f0Var;
            }
        } else {
            b5 b5Var2 = this.f378522d;
            if (b5Var2 != null) {
                b5Var2.a(Integer.valueOf(fVar.f66521b));
                return f0Var;
            }
        }
        return null;
    }
}
