package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.en1;

/* loaded from: classes.dex */
public final class un extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f431921d;

    /* renamed from: e */
    public final /* synthetic */ zn f431922e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431923f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(m82.h hVar, Continuation continuation, zn znVar, kotlin.jvm.internal.c0 c0Var) {
        super(2, continuation);
        this.f431921d = hVar;
        this.f431922e = znVar;
        this.f431923f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new un(this.f431921d, continuation, this.f431922e, this.f431923f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        un unVar = (un) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        unVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        en1 en1Var = (en1) ((m82.i) this.f431921d).f303345b;
        zn znVar = this.f431922e;
        com.tencent.mm.sdk.platformtools.m2.j(znVar.f432357m, "[cgiGetPanelData], success, resp = " + ah0.b0.g(en1Var), null);
        StringBuilder sb6 = new StringBuilder("old-dataVersion = ");
        en1 en1Var2 = znVar.f432358n;
        sb6.append(en1Var2 != null ? Integer.valueOf(en1Var2.getInteger(3)) : null);
        sb6.append(", new-dataVersion = ");
        sb6.append(Integer.valueOf(en1Var.getInteger(3)));
        com.tencent.mm.sdk.platformtools.m2.j(znVar.f432357m, sb6.toString(), null);
        en1 en1Var3 = znVar.f432358n;
        if (en1Var3 == null || en1Var3.getInteger(3) <= en1Var.getInteger(3)) {
            znVar.f432358n = en1Var;
        }
        this.f431923f.f292771d = true;
        return oh5.f0.f319900a;
    }
}
