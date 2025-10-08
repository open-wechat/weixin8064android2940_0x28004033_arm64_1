package qb2;

import kotlin.Result;
import wq4.nf1;
import wq4.p72;

/* loaded from: classes.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d */
    public final /* synthetic */ e4 f335050d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f335051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(e4 e4Var, kotlinx.coroutines.q qVar) {
        super(5);
        this.f335050d = e4Var;
        this.f335051e = qVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        String str;
        xd2.b bVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        p72 p72Var = (p72) obj5;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        if (zBooleanValue) {
            kotlin.jvm.internal.o.e(p72Var, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderManualCloseLiveResp");
            e4 e4Var = this.f335050d;
            e4Var.getClass();
            str = errMsg;
            bVar = new xd2.b(p72Var.getInteger(1), p72Var.getInteger(2), p72Var.getLong(9), p72Var.getInteger(4), md2.k4.f304092a.I0(((zd2.x0) e4Var.l(zd2.x0.class)).f444317q), p72Var.getInteger(5), p72Var.getInteger(6), ((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.getLong(51), p72Var.getInteger(7), 0L, 0L, false, 0L, 0L, null, p72Var.getInteger(8), null, p72Var.getInteger(10), null, null, (nf1) p72Var.getCustom(13), null, p72Var, 2979840, null);
        } else {
            str = errMsg;
            bVar = null;
        }
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f335051e).resumeWith(Result.m311constructorimpl(new m0(zBooleanValue, iIntValue, iIntValue2, str, bVar)));
        return oh5.f0.f319900a;
    }
}
