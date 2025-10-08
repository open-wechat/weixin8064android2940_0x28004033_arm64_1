package wc2;

import com.tencent.mm.sdk.platformtools.m2;
import md2.t4;
import md2.y4;
import oh5.f0;
import zd2.k5;
import zd2.l5;
import zd2.q5;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f390493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar) {
        super(0);
        this.f390493d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        n nVar = this.f390493d;
        int iOrdinal = nVar.f390502r.ordinal();
        f0 f0Var = f0.f319900a;
        vc2.a aVar = nVar.f390495h;
        if (iOrdinal == 0) {
            uc2.r rVar = (uc2.r) aVar;
            rVar.getClass();
            k5 k5Var = (k5) ((q5) rVar.P0(q5.class)).f444021f.getValue();
            long j16 = k5Var != null ? k5Var.f443886b : 0L;
            m2.j("FinderLiveRestrictConsumePlugin", "continueSend: " + j16, null);
            y4.f304305a.e(j16);
            ((q5) rVar.P0(q5.class)).f444026n.postValue(l5.f443934a);
            uc2.s.f372115a.a(t4.f304206g, nVar.f390501q);
            return f0Var;
        }
        if (iOrdinal != 1) {
            return f0Var;
        }
        StringBuilder sb6 = new StringBuilder("consumeVerifyUrl jump: ");
        k5 k5Var2 = nVar.f390504t;
        sb6.append(k5Var2 != null ? k5Var2.f443888d : null);
        m2.j("RestrictConsumeDialogWidget", sb6.toString(), null);
        k5 k5Var3 = nVar.f390504t;
        if (k5Var3 == null || (str = k5Var3.f443888d) == null) {
            return null;
        }
        String str2 = k5Var3.f443887c;
        if (str2 == null) {
            str2 = "";
        }
        ((uc2.r) aVar).a0(new uc2.a(1, str2, str, new k(nVar)));
        return f0Var;
    }
}
