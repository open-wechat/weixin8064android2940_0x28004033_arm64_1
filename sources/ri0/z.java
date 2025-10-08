package ri0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(j0 j0Var) {
        super(0);
        this.f346288d = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        lm0.c cVarC;
        StringBuilder sb6 = new StringBuilder("width:");
        j0 j0Var = this.f346288d;
        sb6.append(j0Var.f());
        sb6.append(" height:");
        sb6.append(j0Var.d());
        m2.j("MicroMsg.LiveCoreRender", sb6.toString(), null);
        in0.d dVar = j0Var.f346179m;
        if (dVar != null) {
            dVar.e(null, j0Var.f(), j0Var.d());
        }
        in0.d dVar2 = j0Var.f346179m;
        if (dVar2 != null && (cVarC = dVar2.c()) != null) {
            int iF = j0Var.f();
            int iD = j0Var.d();
            cVarC.f298751m = iF;
            cVarC.f298752n = iD;
        }
        di5.a aVar = j0Var.f346184r;
        if (aVar != null) {
        }
        return oh5.f0.f319900a;
    }
}
