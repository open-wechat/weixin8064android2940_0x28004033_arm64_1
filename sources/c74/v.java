package c74;

import aw0.s2;
import com.tencent.mm.autogen.mmdata.rpt.TPVideoPlayReportStruct;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ w f20290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f20290d = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f20290d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.plugin.sight.base.b bVarC;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w wVar = this.f20290d;
        if (w6.k(wVar.f20306p) && (bVarC = com.tencent.mm.plugin.sight.base.e.c(wVar.f20306p, true)) != null) {
            TPVideoPlayReportStruct tPVideoPlayReportStruct = wVar.f20291a;
            tPVideoPlayReportStruct.L = bVarC.f152636g;
            tPVideoPlayReportStruct.M = bVarC.f152635f;
            tPVideoPlayReportStruct.f58122J = bVarC.f152637h;
            tPVideoPlayReportStruct.C = bVarC.f152631b;
            tPVideoPlayReportStruct.G = bVarC.f152630a;
            tPVideoPlayReportStruct.E = bVarC.f152632c;
            tPVideoPlayReportStruct.F = bVarC.f152633d;
            tPVideoPlayReportStruct.H = bVarC.f152634e;
            if (bVarC.f152642m) {
                tPVideoPlayReportStruct.D = 1L;
            } else if (s2.b(wVar.f20306p)) {
                wVar.f20291a.D = 2L;
            }
            TPVideoPlayReportStruct tPVideoPlayReportStruct2 = wVar.f20291a;
            if (tPVideoPlayReportStruct2.f58131h <= 0) {
                tPVideoPlayReportStruct2.f58131h = w6.l(wVar.f20306p);
            }
        }
        wVar.f20291a.k();
        return f0.f319900a;
    }
}
