package cp2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.n62;
import zd2.v0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f205185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar) {
        super(0);
        this.f205185d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f205185d;
        m2.j(uVar.f205192g, "forceUpdateBubble", null);
        n62 n62Var = ((v0) uVar.f205190e.a(v0.class)).O5;
        if (n62Var == null) {
            m2.j(uVar.f205192g, "update wording votingInfo is null", null);
            aj0.c.e(uVar.f205191f, aj0.b.f3805r2, null, 2, null);
        } else if (n62Var.getInteger(3) < 0 || !(n62Var.getInteger(4) == 1 || n62Var.getInteger(4) == 1)) {
            b bVar = uVar.f205193h;
            if (bVar != null) {
                ((y) bVar).B(new p(uVar));
            }
        } else {
            b bVar2 = uVar.f205193h;
            if (bVar2 != null) {
                ((y) bVar2).C(new o(uVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
