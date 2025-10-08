package vy2;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ipcall.j;
import com.tencent.mm.plugin.ipcall.l;
import com.tencent.mm.plugin.ipcall.model.p;
import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.ipcall.ui.l6;
import com.tencent.mm.plugin.voip.model.b2;
import com.tencent.mm.plugin.voip.model.e;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Stack;
import nt0.n8;
import ty2.g;
import yy2.o;

/* loaded from: classes13.dex */
public class a extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f387171a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Looper looper) {
        super(looper);
        this.f387171a = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws IllegalStateException {
        int iIntValue;
        if (message == null || message.what != 59998) {
            return;
        }
        int i16 = message.arg1;
        c cVar = this.f387171a;
        if (i16 == 4) {
            m2.j("MicroMsg.IPCallEngineManager", "NOTIFY_FROM_JNI_STARTDEVFAILED", null);
            b bVar = cVar.f387177f;
            if (bVar != null) {
                j jVar = (j) bVar;
                m2.j("MicroMsg.IPCallManager", "onStartEngineFailed, currentState: %s", r.Ia().a());
                if (jVar.l(6, 0)) {
                    jVar.k(6, null, a3.f181960a.getString(R.string.f46759aq1), 1);
                    return;
                }
                return;
            }
            return;
        }
        if (i16 == 5) {
            m2.j("MicroMsg.IPCallEngineManager", "NOTIFY_FROM_JNI_RESET", null);
            int i17 = message.arg2;
            if (i17 == 4) {
                m2.j("MicroMsg.IPCallEngineManager", "CHANNEL_EVENT_BROKEN", null);
                b bVar2 = cVar.f387177f;
                if (bVar2 != null) {
                    ((j) bVar2).i(34);
                    return;
                }
                return;
            }
            if (i17 == 1) {
                m2.j("MicroMsg.IPCallEngineManager", "CHANNEL_EVENT_FAIL", null);
                b bVar3 = cVar.f387177f;
                if (bVar3 != null) {
                    ((j) bVar3).i(20);
                    return;
                }
                return;
            }
            if (i17 == 5) {
                m2.j("MicroMsg.IPCallEngineManager", "CHANNEL_EVENT_NETWORK_ERROR", null);
                b bVar4 = cVar.f387177f;
                if (bVar4 != null) {
                    ((j) bVar4).i(30);
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 6) {
            if (i16 == 9) {
                m2.j("MicroMsg.IPCallEngineManager", "NOTIFY_FROM_JNI_FIRST_PKT", null);
                return;
            }
            if (i16 != 10) {
                return;
            }
            m2.j("MicroMsg.IPCallEngineManager", "NOTIFY_FROM_JNI_ANSWER_MARK", null);
            cVar.getClass();
            m2.j("MicroMsg.IPCallEngineManager", "handleChannelAccept", null);
            p pVarKa = r.Ka();
            pVarKa.getClass();
            m2.j("MicroMsg.IPCallSvrLogic", "handleChannelAccept", null);
            if (pVarKa.f134030w) {
                m2.j("MicroMsg.IPCallSvrLogic", "current status has accepted, ignore channel accept", null);
                return;
            }
            pVarKa.f134031x = true;
            g gVar = pVarKa.f134028u;
            if (gVar != null) {
                gVar.f368076m = 2;
                n8.e().g(new o(gVar.f368064a, gVar.f368065b, gVar.b(), pVarKa.f134028u.f368066c, true));
            }
            pVarKa.k(2);
            return;
        }
        if (cVar.f387175d) {
            return;
        }
        v2protocal v2protocalVar = cVar.f387172a;
        if (v2protocalVar.startEngine() == 0) {
            v2protocalVar.K0 = 0;
        } else {
            v2protocalVar.K0 = 1;
        }
        v2protocalVar.setInactive();
        cVar.f387175d = true;
        b bVar5 = cVar.f387177f;
        if (bVar5 != null) {
            j jVar2 = (j) bVar5;
            m2.j("MicroMsg.IPCallManager", "onChannelConnected, currentState: %s", r.Ia().a());
            r.Fa().f();
            j.f133973u.removeCallbacks(jVar2.f133983p);
            if (r.Ia().b()) {
                uy2.d dVarGa = r.ga();
                dVarGa.f376886b.q("ipcall", 4);
                dVarGa.f376886b.getClass();
                dVarGa.f376886b.getClass();
                sy2.b bVar6 = dVarGa.f376886b;
                uy2.c cVar2 = bVar6.f359548l;
                if (cVar2 != null && !cVar2.f376882c) {
                    m2.j("MicroMsg.IPCallAudioPlayer", "startPlay", null);
                    if (cVar2.f376880a == null) {
                        e eVar = new e();
                        cVar2.f376880a = eVar;
                        eVar.c(v2protocal.f166766c2, 1, 20, 1);
                    }
                    cVar2.f376880a.b(a3.f181960a, false);
                    e eVar2 = cVar2.f376880a;
                    eVar2.f166373q = new uy2.a(cVar2);
                    if (eVar2.d() <= 0) {
                        d dVarCa = r.Ca();
                        if (dVarCa.F == 0) {
                            dVarCa.F = 1;
                        }
                    }
                    cVar2.f376884e.a(cVar2.f376883d);
                    cVar2.f376882c = true;
                }
                sy2.a aVar = bVar6.f359547k;
                int iIntValue2 = -1;
                Stack stack = bVar6.f304749h;
                if (aVar != null) {
                    if (stack.empty()) {
                        iIntValue = -1;
                    } else {
                        Object objLastElement = stack.lastElement();
                        kotlin.jvm.internal.o.f(objLastElement, "lastElement(...)");
                        iIntValue = ((Number) objLastElement).intValue();
                    }
                    ((l6) aVar).e(iIntValue == 3);
                }
                sy2.a aVar2 = bVar6.f359547k;
                if (aVar2 != null) {
                    if (!stack.empty()) {
                        Object objLastElement2 = stack.lastElement();
                        kotlin.jvm.internal.o.f(objLastElement2, "lastElement(...)");
                        iIntValue2 = ((Number) objLastElement2).intValue();
                    }
                    ((l6) aVar2).d(iIntValue2 == 4);
                }
            }
            d dVarCa2 = r.Ca();
            dVarCa2.getClass();
            m2.j("MicroMsg.IPCallReportHelper", "channelConnect", null);
            dVarCa2.f387185h = 1;
            r.ga().c();
            if (!r.Ia().c() || jVar2.f133976f) {
                return;
            }
            d dVarCa3 = r.Ca();
            if (dVarCa3.f387198u == 0) {
                dVarCa3.f387198u = System.currentTimeMillis();
            }
            r.ma().f387172a.setActive();
            jVar2.f133976f = true;
            jVar2.f133986s = x8.i1();
            jVar2.n();
            l lVar = jVar2.f133974d;
            if (lVar != null) {
                ((l6) lVar).f();
            }
            bz2.l lVar2 = jVar2.f133975e;
            if (lVar2 != null && lVar2.systemRowid != -1) {
                lVar2.field_status = 3;
                r.Ba().G0(lVar2);
            }
            d dVarCa4 = r.Ca();
            if (dVarCa4.f387203z == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                dVarCa4.f387203z = jCurrentTimeMillis;
                dVarCa4.A = jCurrentTimeMillis - dVarCa4.f387195r;
            }
            b2.a().d();
            b2.a().b(jVar2);
        }
    }
}
