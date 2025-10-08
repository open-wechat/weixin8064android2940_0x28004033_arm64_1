package a93;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import gf5.dw;
import gf5.v70;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class q extends ug0.g {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f1794f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f1795g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f1794f = oh5.h.a(m.f1789d);
        this.f1795g = oh5.h.a(l.f1788d);
    }

    @Override // ug0.g
    public void A3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.MultiTaskAffFsc", "registerAffSyncCppToNativeManager", null);
        ((s01.f) ((y20.i) n0.c(y20.i.class))).aa();
        com.tencent.wechat.aff.star.j.f202973a = h.f1781a;
        String strI = w6.i(q7.b("multitask"), false);
        if (!w6.k(strI)) {
            w6.v(strI);
        }
        m2.j("MicroMsg.MultiTaskAffFsc", "db init result: " + com.tencent.wechat.aff.star.d.f202965b.e(strI), null);
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.MultiTaskAffFsc", "onAccountInit", null);
        C3(new p(this));
    }

    public final int I3(int i16) {
        if (i16 == 1) {
            return 5;
        }
        if (i16 == 2) {
            return 9;
        }
        if (i16 == 3) {
            return 7;
        }
        if (i16 == 4) {
            return 8;
        }
        switch (i16) {
            case 22:
                return 10;
            case 23:
                return 11;
            case 24:
                return 4;
            case 25:
                return 3;
            case 26:
                return 1;
            case 27:
                return 2;
            default:
                return 0;
        }
    }

    public final d93.b J3() {
        return (d93.b) ((oh5.n) this.f1794f).getValue();
    }

    public final int K3(dw dwVar) {
        if (dwVar == null) {
            return -1;
        }
        int i16 = dwVar.b().f245289d;
        int i17 = 2;
        if (i16 != 9) {
            if (i16 == 1) {
                return 26;
            }
            if (i16 == 2) {
                return 27;
            }
            i17 = 3;
            if (i16 == 3) {
                return 25;
            }
            if (i16 == 4) {
                return 24;
            }
            if (i16 == 11) {
                return 23;
            }
            if (i16 == 5) {
                return 1;
            }
            if (i16 != 7) {
                if (i16 == 8) {
                    return 4;
                }
                return i16 == 10 ? 22 : -1;
            }
        }
        return i17;
    }

    public final MultiTaskInfo L3(int i16, dw dwVar) {
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_type = K3(dwVar);
        multiTaskInfo.field_id = dwVar.b().c();
        multiTaskInfo.field_createTime = dwVar.b().f245295m * 1000;
        multiTaskInfo.field_updateTime = dwVar.f239422e * 1000;
        v70 v70VarB = dwVar.b();
        com.tencent.mm.protobuf.g gVar = v70VarB.f245300r[11] ? v70VarB.f245299q : com.tencent.mm.protobuf.g.f181695b;
        if (gVar != null) {
            multiTaskInfo.field_data = gVar.g();
        }
        Iterator it = ((zq.e) ((zq.c) zq.g.f(u50.e.class)).all()).iterator();
        while (it.hasNext()) {
            zq.q qVar = (zq.q) it.next();
            if (qVar.hasKey(Integer.valueOf(K3(dwVar)))) {
                u50.e eVar = (u50.e) qVar.get();
                MultiTaskInfo multiTaskInfoK4 = eVar != null ? eVar.k4(dwVar) : null;
                multiTaskInfo.field_showData = multiTaskInfoK4 != null ? multiTaskInfoK4.field_showData : null;
                multiTaskInfo.E0().set(1, dwVar.b().getTitle());
                u0 u0Var = u0.f141695a;
                kotlin.jvm.internal.o.f(dwVar.b().c(), "getBid(...)");
                multiTaskInfo.E0().set(7, Boolean.valueOf(!w6.k(u0Var.b(r2))));
            }
        }
        return multiTaskInfo;
    }
}
