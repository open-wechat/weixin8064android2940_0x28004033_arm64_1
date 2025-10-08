package f74;

import android.content.Context;
import wq4.rg4;

/* loaded from: classes9.dex */
public final class o5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f226885a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ iv0.r f226886b;

    public o5(Context context, iv0.r rVar) {
        this.f226885a = context;
        this.f226886b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            rg4 rg4Var = (rg4) fVar.f66523d;
            da3.h2.f209469a.b(this.f226885a, rg4Var.f409047d, rg4Var.f409048e, rg4Var.f409049f, rg4Var.f409050g, this.f226886b, null, n5.f226855a);
        }
        return oh5.f0.f319900a;
    }
}
