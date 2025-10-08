package fl1;

import wq4.kx6;
import wq4.mz2;

/* loaded from: classes6.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f231267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar) {
        super(0);
        this.f231267d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        mz2 mz2Var;
        com.tencent.mm.protobuf.g gVar;
        o oVar = this.f231267d;
        lh4.a aVar = oVar.f231284h;
        if (aVar != null && (mz2Var = aVar.f298191b) != null && (gVar = mz2Var.f405272n) != null) {
            return gVar;
        }
        kx6 kx6VarA = o.a(oVar);
        if (kx6VarA != null) {
            return kx6VarA.f403588v;
        }
        return null;
    }
}
