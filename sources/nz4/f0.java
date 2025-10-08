package nz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.g9;
import nt0.kc;
import r53.i3;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i0 f315663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var) {
        super(1);
        this.f315663d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g73.f fVar;
        rn0.q qVar;
        g73.f fVar2;
        Object next;
        String strJ;
        jy4.e state = (jy4.e) obj;
        kotlin.jvm.internal.o.g(state, "state");
        jy4.f fVar3 = (jy4.f) state.a(jy4.f.class);
        i0 i0Var = this.f315663d;
        if (fVar3 != null && fVar3.f284752b && i0Var.f315684g == 1) {
            i0Var.R3(false);
        }
        jy4.q qVar2 = (jy4.q) state.a(jy4.q.class);
        if (qVar2 != null) {
            i0Var.getClass();
            s53.d0 d0Var = qVar2.f284770b;
            ArrayList arrayList = d0Var != null ? d0Var.f351946c : null;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    long msgId = ((i8) next).getMsgId();
                    Long lM3 = i0Var.M3();
                    if (lM3 != null && msgId == lM3.longValue()) {
                        break;
                    }
                }
                i8 i8Var = (i8) next;
                if (i8Var != null) {
                    jy4.e eVarK3 = i0Var.K3();
                    if (d3.E4(eVarK3 != null ? eVarK3.f284736h : null) && i8Var.J0() == 0) {
                        strJ = i8Var.j();
                        if (strJ != null) {
                            strJ = g9.u(strJ);
                        }
                    } else {
                        strJ = i8Var.j();
                    }
                    rn0.q qVarU = rn0.q.u(strJ);
                    if (qVarU != null) {
                        i0Var.f315684g = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Fa(i8Var, i0Var.J3());
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "update msgId:%s newType:%s newFileStatus:%s", i0Var.M3(), Integer.valueOf(qVarU.f347435i), Integer.valueOf(i0Var.f315684g));
                        if (qVarU.f347435i == 6) {
                            AppCompatActivity activity = i0Var.getActivity();
                            kotlin.jvm.internal.o.g(activity, "activity");
                            ft4.f fVarD3 = ((j1) d05.z.f207384a.a(activity).a(j1.class)).D3();
                            if (fVarD3 != null) {
                                fVarD3.v(new jy4.i(false));
                            }
                        }
                    }
                }
            }
        }
        if (((jy4.c) state.a(jy4.c.class)) != null) {
            if (i0Var.T3()) {
                i8 i8VarN3 = i0Var.N3();
                if (i0Var.M3() == null || i8VarN3 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "onCreate: msgInfo or msgId is null", null);
                } else {
                    com.tencent.mm.pluginsdk.model.app.d dVarJ3 = i0Var.J3();
                    if (dVarJ3 != null) {
                        i0Var.L3(false);
                        dVarJ3.field_status = 101;
                        dVarJ3.field_lastModifyTime = kc.e();
                        l5.aa().update(dVarJ3, new String[0]);
                    }
                    jp1.s sVar = (jp1.s) bv4.n0.c(jp1.s.class);
                    long jP0 = i8VarN3.P0();
                    String strG0 = i8VarN3.G0();
                    kotlin.jvm.internal.o.f(strG0, "getFromUsername(...)");
                    ((bf3.e) sVar).da(jP0, strG0, true, i8VarN3.getCreateTime());
                    kotlinx.coroutines.l.d(us4.m.b(i0Var.getActivity()), null, null, new e0(i8VarN3, i0Var, null), 3, null);
                    i0Var.R3(false);
                }
            } else {
                i0Var.R3(false);
            }
        }
        jy4.s sVar2 = (jy4.s) state.a(jy4.s.class);
        if (sVar2 != null) {
            i0Var.W3(sVar2.f284771b);
        }
        jy4.u uVar = (jy4.u) state.a(jy4.u.class);
        if (uVar != null) {
            if (uVar.f284772b) {
                com.tencent.mm.pluginsdk.model.app.d dVarJ32 = i0Var.J3();
                if (dVarJ32 != null) {
                    long j16 = dVarJ32.field_status;
                    if (j16 != 199) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "summerapp roundProgressBar onClick but scene is null and set status[%d] paused", Long.valueOf(j16));
                        dVarJ32.field_status = 102L;
                        dVarJ32.field_lastModifyTime = kc.e();
                        l5.aa().update(dVarJ32, new String[0]);
                        jy4.e eVarK32 = i0Var.K3();
                        if (eVarK32 != null) {
                            eVarK32.G = false;
                        }
                    }
                }
                jy4.e eVarK33 = i0Var.K3();
                String str = eVarK33 != null ? eVarK33.f284736h : null;
                if (str == null) {
                    str = "";
                }
                jy4.e eVarK34 = i0Var.K3();
                ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Ca(new h00.f(str, (eVarK34 == null || (fVar2 = eVarK34.f284737i) == null) ? 0L : fVar2.getLong(fVar2.f236587d + 1)));
            } else {
                jy4.e eVarK35 = i0Var.K3();
                if (eVarK35 == null || (fVar = eVarK35.f284737i) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "dealUploadingPause: simpleMsgInfo is null", null);
                } else {
                    jy4.e eVarK36 = i0Var.K3();
                    String str2 = (eVarK36 == null || (qVar = eVarK36.f284738m) == null) ? null : qVar.f347423f;
                    if (str2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "dealUploadingPause: appMsgContent is null", null);
                    } else {
                        int i16 = fVar.f236587d;
                        com.tencent.mm.pluginsdk.model.app.t0.x(fVar.getLong(i16 + 0), fVar.getString(i16 + 3), str2);
                        i0Var.R3(false);
                    }
                }
            }
        }
        if (((jy4.z) state.a(jy4.z.class)) != null) {
            i0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "start receive file", null);
            jy4.e eVarK37 = i0Var.K3();
            Integer numValueOf = eVarK37 != null ? Integer.valueOf(eVarK37.f284744s) : null;
            i8 i8VarN32 = i0Var.N3();
            if (i8VarN32 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "msgInfo is null", null);
            } else {
                if (numValueOf != null && numValueOf.intValue() == 74) {
                    ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarN32, null, 1, true);
                } else {
                    ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarN32, null, 0, true);
                }
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarN32.getMsgId(), i8VarN32, true);
                if (numValueOf != null && numValueOf.intValue() == 74) {
                    i0Var.R3(true);
                } else {
                    i0Var.R3(true);
                    if (i0Var.T3()) {
                        i8 i8VarN33 = i0Var.N3();
                        if (i8VarN33 == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "msgInfo is null", null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "startToDownloadFile", null);
                            i0Var.I3();
                            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
                            com.tencent.mm.modelsimple.h1.P(i8VarN33);
                        }
                    }
                }
                ep4.h hVar = ep4.h.f223017a;
                jy4.e eVarK38 = i0Var.K3();
                hVar.d(i8VarN32, eVarK38 != null ? eVarK38.f284738m : null);
            }
        }
        jy4.w wVar = (jy4.w) state.a(jy4.w.class);
        if (wVar != null) {
            i0Var.R3(wVar.f284775b);
        }
        if (((jy4.a) state.a(jy4.a.class)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "cancel receive file", null);
            i8 i8VarN34 = i0Var.N3();
            if (i8VarN34 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "msgInfo is null", null);
            } else {
                ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarN34, null, 5, true);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarN34.getMsgId(), i8VarN34, true);
                i0Var.R3(false);
            }
        }
        s.e.a(state.a(jy4.y.class));
        return oh5.f0.f319900a;
    }
}
