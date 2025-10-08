package y62;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k21;
import wq4.sv1;

/* loaded from: classes3.dex */
public final class tl extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431824d;

    /* renamed from: e */
    public final /* synthetic */ m82.h f431825e;

    /* renamed from: f */
    public final /* synthetic */ xl f431826f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl(m82.h hVar, Continuation continuation, xl xlVar) {
        super(2, continuation);
        this.f431825e = hVar;
        this.f431826f = xlVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new tl(this.f431825e, continuation, this.f431826f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((tl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431824d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k21 k21Var = (k21) ((m82.i) this.f431825e).f303345b;
            xl xlVar = this.f431826f;
            String str = xlVar.f432177m;
            StringBuilder sb6 = new StringBuilder("getLiveNotice: cgi success\uff0c noticeSize=");
            sv1 sv1Var = (sv1) k21Var.getCustom(4);
            sb6.append((sv1Var == null || (list = sv1Var.getList(0)) == null) ? null : new Integer(list.size()));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            rl rlVar = new rl(xlVar, k21Var, null);
            this.f431824d = 1;
            if (kotlinx.coroutines.l.g(f3Var, rlVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
