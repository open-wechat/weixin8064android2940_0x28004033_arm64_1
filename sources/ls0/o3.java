package ls0;

import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootAlgoGrade;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingBeautyScript;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingBeautySeparatedOcc;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingBeautySkinSegment;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingGanMarker;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingGanSmooth;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o3 extends vh5.l implements di5.p {
    public o3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new o3((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        zj0.p0 p0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.f(null, new n3(null), 1, null);
        g5 g5Var = g5.f299614a;
        float f16 = g5.f299615b;
        if (f16 >= 0.0d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "device cpu score: " + f16, null);
            g5Var.q().q("kFAAnalysisCpuScore", String.valueOf(f16));
        }
        float f17 = g5.f299616c;
        if (f17 >= 0.0d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "device gpu score: " + f17, null);
            g5Var.q().q("kFAAnalysisGpuScore", String.valueOf(f17));
        }
        if (((oy1.e) g5Var.p()).Ta(new RepairerConfigShootComposingBeautyScript()) == 1) {
            g5Var.q().q("CSUseBeautyScript", "1");
        } else {
            g5Var.q().q("CSUseBeautyScript", "0");
        }
        if (((oy1.e) g5Var.p()).Ta(new RepairerConfigShootComposingGanMarker()) == 1) {
            g5Var.q().q("kBUEnableBeautyScriptDebug", "1");
        } else {
            g5Var.q().q("kBUEnableBeautyScriptDebug", "0");
        }
        boolean z16 = f16 >= 40.0f && f17 >= 140.0f;
        boolean z17 = ((oy1.e) g5Var.p()).Ta(new RepairerConfigShootComposingGanSmooth()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "[enableGanSmoothFromExpr] isDeviceOk:" + z16 + " enable:" + z17, null);
        if (z16 && z17) {
            g5Var.q().q("CSEnableGanSmooth", "1");
            g5Var.q().q("GanGpuDevice", "1.0");
        } else {
            g5Var.q().q("CSEnableGanSmooth", "0");
        }
        if (((oy1.e) g5Var.p()).Ta(new RepairerConfigShootComposingBeautySkinSegment()) == 1) {
            g5Var.q().q("kCSEnableBeautySkinSeg", "1");
        } else {
            g5Var.q().q("kCSEnableBeautySkinSeg", "0");
        }
        if (((oy1.e) g5Var.p()).Ta(new RepairerConfigShootComposingBeautySeparatedOcc()) == 1) {
            g5Var.q().q("kCSEnableSeparatedOccForMakeup", "1");
        } else {
            g5Var.q().q("kCSEnableSeparatedOccForMakeup", "0");
        }
        if (((oy1.e) g5Var.p()).Ta(new RepairerConfigShootAlgoGrade()) == 1) {
            for (Map.Entry entry : ((HashMap) ((wm4.v2) ((lc0.s) bv4.n0.c(lc0.s.class))).da(lc0.u.f297417o)).entrySet()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "Device algo config: " + ((String) entry.getKey()) + " = " + ((String) entry.getValue()), null);
                g5Var.q().q((String) entry.getKey(), (String) entry.getValue());
            }
        }
        w2 w2Var = w2.f300102d;
        if (!w2Var.d() || w2Var.a() == null) {
            g5 g5Var2 = g5.f299614a;
            p0Var = (q9) kotlinx.coroutines.l.f(null, new u3(null), 1, null);
            if (p0Var == null) {
                return null;
            }
            g5.f299632s = p0Var;
        } else {
            g5 g5Var3 = g5.f299614a;
            p0Var = (vb) kotlinx.coroutines.l.f(null, new w3(null), 1, null);
            if (p0Var == null) {
                return null;
            }
            g5.f299632s = p0Var;
        }
        return p0Var;
    }
}
