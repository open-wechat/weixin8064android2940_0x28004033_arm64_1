package qb2;

import android.content.Context;
import wq4.uh2;

/* loaded from: classes3.dex */
public final class t3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rb2.h0 f334936a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f334937b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334938c;

    public t3(rb2.h0 h0Var, Context context, tb2.e eVar) {
        this.f334936a = h0Var;
        this.f334937b = context;
        this.f334938c = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        uh2 uh2Var = (uh2) fVar.f66523d;
        rb2.h0 h0Var = this.f334936a;
        if (h0Var != null) {
            kotlin.jvm.internal.o.d(uh2Var);
            h0Var.a(i16, i17, str, uh2Var);
        }
        Context context = this.f334937b;
        if (i16 == 0 && i17 == 0) {
            md2.k4.f304092a.L(uh2Var.getInteger(2), context, this.f334938c);
        } else if (md2.j4.f304079a.E()) {
            tw4.u7.makeText(context, i17 + ':' + str, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
