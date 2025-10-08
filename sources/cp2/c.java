package cp2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.n62;
import zd2.v0;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f205146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f205146d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar;
        e eVar = this.f205146d;
        if (((v0) eVar.P0(v0.class)).W4() && (aVar = eVar.f205151r) != null) {
            u uVar = (u) aVar;
            n62 n62Var = ((v0) uVar.f205190e.a(v0.class)).O5;
            if (n62Var == null) {
                m2.j(uVar.f205192g, "resume votingInfo is null", null);
                aj0.c.e(uVar.f205191f, aj0.b.f3805r2, null, 2, null);
            } else {
                ah0.v.V(new j(n62Var, uVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
