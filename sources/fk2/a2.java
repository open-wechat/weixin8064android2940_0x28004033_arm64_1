package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderPostStruct;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a2 extends vh5.l implements di5.p {
    public a2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new a2((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        byte[] bArrO;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k2 k2Var = k2.f230402a;
        String strA = k2.a(k2Var);
        boolean zK = w6.k(strA);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zK || (bArrO = w6.O(strA, 0, -1)) == null) {
            return f0Var;
        }
        try {
            FinderFeedReportObject finderFeedReportObject = new FinderFeedReportObject();
            finderFeedReportObject.parseFrom(bArrO);
            FinderPostStruct finderPostStruct = new FinderPostStruct();
            k2.e(k2Var, finderPostStruct, 0, 6, finderFeedReportObject, null, false, 48, null);
            finderPostStruct.k();
            ((f3) bv4.n0.c(f3.class)).Dg(finderPostStruct);
            w6.h(strA);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "checkReportKillProcExit", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderPostReportLogic", e16, "checkReportKillProcExit", new Object[0]);
        }
        return f0Var;
    }
}
