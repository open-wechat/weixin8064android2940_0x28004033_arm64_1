package ub0;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.shadow.dynamic.host.FailedException;
import dz0.w6;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import mh4.a1;
import oh5.f0;
import org.json.JSONException;
import pp2.f5;
import sb0.a3;
import sb0.n2;
import tb0.c1;
import tb0.d1;
import tb0.e1;
import tb0.f1;
import tb0.g1;
import tb0.h1;
import tb0.i1;
import tb0.j1;
import tb0.k1;
import tb0.y0;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q f371786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar) {
        super(1);
        this.f371786d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ra raVar;
        x state = (x) obj;
        kotlin.jvm.internal.o.g(state, "state");
        q qVar = this.f371786d;
        qVar.getClass();
        ft4.d dVar = state.f233567d;
        y0 y0Var = qVar.f371792h;
        if (dVar != null && (dVar instanceof i1)) {
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onObserveRedDotReceived", null);
            ra raVar2 = ((i1) dVar).f362967b;
            if (raVar2 != null) {
                Iterator it = raVar2.R0().iterator();
                while (it.hasNext()) {
                    ((vb0.a) y0Var).a("red_dot_received", raVar2, (kr2) it.next(), null);
                }
            }
            ((n2) ((a1) n0.c(a1.class))).ga(20);
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof f1)) {
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onObserveRedDotExpired", null);
            ra raVar3 = ((f1) dVar2).f362961b;
            if (raVar3 != null) {
                ((vb0.a) y0Var).a("red_dot_expired", raVar3, null, null);
            }
        }
        ft4.d dVar3 = state.f233567d;
        ug0.o oVar = qVar.f372752d;
        if (dVar3 != null && (dVar3 instanceof d1)) {
            StringBuilder sb6 = new StringBuilder("onObserveRedDotUpdates, redDotResult: ");
            com.tencent.mm.plugin.finder.extension.reddot.a aVar = ((d1) dVar3).f362955b;
            sb6.append(aVar);
            sb6.append(", isShow: ");
            sb6.append(aVar != null ? Boolean.valueOf(aVar.f99557a) : null);
            sb6.append(", path: ");
            sb6.append(aVar != null ? aVar.f99561e : null);
            sb6.append(", field_tips_uuid: ");
            String str = (aVar == null || (raVar = aVar.f99559c) == null) ? null : raVar.field_tips_uuid;
            if (str == null) {
                str = "null";
            }
            sb6.append(str);
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", sb6.toString(), null);
            y0 y0VarFa = ((a3) ((tb0.a1) n0.c(tb0.a1.class))).Fa();
            String str2 = aVar != null ? aVar.f99561e : null;
            vb0.a aVar2 = (vb0.a) y0VarFa;
            aVar2.getClass();
            m2.j("MicroMsg.WebSearchRedDotReporter", "resetExpose, path: " + str2, null);
            if (str2 != null) {
                ((ConcurrentHashMap) aVar2.f380740a).remove(str2);
                ((ConcurrentHashMap) aVar2.f380741b).remove(str2);
            }
            ft4.f fVarDa = oVar.da();
            if (fVarDa != null) {
                fVarDa.v(new c1(aVar));
            }
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof e1)) {
            e1 e1Var = (e1) dVar4;
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onObserveRedDotErased", null);
            vb0.a aVar3 = (vb0.a) y0Var;
            ra raVar4 = e1Var.f362956b;
            kr2 kr2Var = e1Var.f362957c;
            if (raVar4 == null) {
                aVar3.getClass();
                m2.s("MicroMsg.WebSearchRedDotReporter", "reportErased, invalid params, ctrInfo: " + raVar4 + ", showInfo: " + kr2Var, null);
            } else {
                aVar3.a("red_dot_erase", raVar4, kr2Var, null);
            }
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof j1)) {
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onObserveCheckDBRequest, fromBiz: " + ((j1) dVar5).f362971b, null);
            com.tencent.mm.plugin.finder.extension.reddot.a aVar4 = new com.tencent.mm.plugin.finder.extension.reddot.a(false, null, null, "");
            ft4.f fVarDa2 = oVar.da();
            if (fVarDa2 != null) {
                fVarDa2.v(new c1(aVar4));
            }
        }
        ft4.d dVar6 = state.f233567d;
        if (dVar6 != null && (dVar6 instanceof k1)) {
            k1 k1Var = (k1) dVar6;
            StringBuilder sb7 = new StringBuilder("onObserveSyncRequest, syncScene: ");
            sb7.append(k1Var.f362972b);
            sb7.append(", cgiBizId: ");
            int i16 = k1Var.f362973c;
            sb7.append(i16);
            sb7.append(", shouldCheckConfig: false, ctxBuffer: ");
            byte[] bArr = k1Var.f362974d;
            sb7.append(bArr);
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", sb7.toString(), null);
            qVar.J3(k1Var.f362972b, i16, false, bArr);
        }
        ft4.d dVar7 = state.f233567d;
        if (dVar7 != null && (dVar7 instanceof h1)) {
            h1 h1Var = (h1) dVar7;
            StringBuilder sb8 = new StringBuilder("onObserveWebSearchPage, pageEvent: ");
            sb8.append(h1Var.f362965b);
            sb8.append(", scene: ");
            int i17 = h1Var.f362966c;
            sb8.append(i17);
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", sb8.toString(), null);
            int[] iArr = i.f371776a;
            androidx.lifecycle.m mVar = h1Var.f362965b;
            int i18 = iArr[mVar.ordinal()];
            if (i17 == 20) {
                if (mVar == androidx.lifecycle.m.ON_CREATE) {
                    qVar.J3(3000, 8, false, null);
                    ((w6) ((f5) n0.c(f5.class))).ke().Q("Search.Entrance");
                } else if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                    ((w6) ((f5) n0.c(f5.class))).ke().Q("Search.Entrance");
                }
            }
        }
        ft4.d dVar8 = state.f233567d;
        if (dVar8 != null && (dVar8 instanceof g1)) {
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "requestRedDotSync onFindMoreResume.", null);
            qVar.J3(FailedException.ERROR_CODE_RELOAD_RUNTIME_EXCEPTION, 8, true, null);
        }
        return f0.f319900a;
    }
}
