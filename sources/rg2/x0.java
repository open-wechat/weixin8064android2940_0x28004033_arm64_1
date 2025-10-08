package rg2;

import java.util.concurrent.CancellationException;

/* loaded from: classes9.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(z1 z1Var) {
        super(1);
        this.f345850d = z1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Throwable) obj) instanceof CancellationException) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "invokeOnCompletion: cgi is cancel", null);
            String cacheBusinessKey = this.f345850d.R;
            kotlin.jvm.internal.o.g(cacheBusinessKey, "cacheBusinessKey");
            jq1.d dVarA = jq1.c.f282100b.a().a("7312+0+" + cacheBusinessKey + "+0");
            zg2.j jVar = dVarA instanceof zg2.j ? (zg2.j) dVarA : null;
            if (jVar != null) {
                jVar.g();
            }
        }
        return oh5.f0.f319900a;
    }
}
