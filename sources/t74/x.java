package t74;

import b94.e2;
import b94.k2;
import bv4.n0;
import com.tencent.mm.app.q2;
import com.tencent.mm.autogen.mmdata.rpt.TingAudioPushLogStruct;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import f74.k8;
import f74.v4;
import pa0.e4;
import pa0.m4;
import pa0.t1;
import rd5.t0;
import rd5.u0;
import urgen.ur_0025.UR_C8FE;
import urgen.ur_2BA9.UR_5769;
import vj.i9;
import vj.j9;
import vj.k9;

/* loaded from: classes9.dex */
public final class x extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        BaseObjectDef baseObjectDefIa;
        i9 i9VarMa = ((m4) ((k9) n0.c(k9.class))).Ma();
        if (i9VarMa != null && (baseObjectDefIa = ((k8) i9VarMa).Ia()) != null) {
            UR_5769.UR_B6B3(((do5.u) baseObjectDefIa).getCppPointer());
        }
        z74.l.f442493b = true;
        TingAudioPushConfigLogic tingAudioPushConfigLogic = (TingAudioPushConfigLogic) ((oh5.n) ((t1) n0.c(t1.class)).f326076d).getValue();
        m2.j(tingAudioPushConfigLogic.f164643a, "tryHidePush", null);
        tingAudioPushConfigLogic.f164663u.a(true);
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        int i16;
        boolean z16;
        BaseObjectDef baseObjectDefIa;
        i9 i9VarMa = ((m4) ((k9) n0.c(k9.class))).Ma();
        if (i9VarMa != null && (baseObjectDefIa = ((k8) i9VarMa).Ia()) != null) {
            UR_5769.UR_7C26(((do5.u) baseObjectDefIa).getCppPointer());
        }
        z74.l.f442493b = false;
        if (z74.l.f442492a) {
            z74.l.f442492a = false;
            synchronized (k8.class) {
                z16 = k8.f226797p;
            }
            if (!z16) {
                m2.j("MicroMsg.TingAudioFocusLossToastLogic", "TingServicesImpl is not initialized", null);
            } else if (v4.b(o74.r.f317237d.j0()).j()) {
                u0 u0Var = t0.f344539d;
                z74.k kVar = z74.k.f442490d;
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(kVar, 200L, false);
            } else {
                m2.j("MicroMsg.TingAudioFocusLossToastLogic", "is not in paused state", null);
            }
        }
        TingAudioPushConfigLogic tingAudioPushConfigLogic = (TingAudioPushConfigLogic) ((oh5.n) ((t1) n0.c(t1.class)).f326076d).getValue();
        if (tingAudioPushConfigLogic.b(false)) {
            y84.a.f432916a.i(tingAudioPushConfigLogic.f164644b, (int) (System.currentTimeMillis() / 1000));
            tingAudioPushConfigLogic.f164664v = System.currentTimeMillis();
            if (tingAudioPushConfigLogic.I == null) {
                TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
                tingAudioPushLogStruct.f58380d = tingAudioPushConfigLogic.f164649g;
                tingAudioPushLogStruct.k();
                i16 = 2;
            } else {
                TingAudioPushLogStruct tingAudioPushLogStruct2 = new TingAudioPushLogStruct();
                tingAudioPushLogStruct2.f58380d = tingAudioPushConfigLogic.f164650h;
                tingAudioPushLogStruct2.k();
                i16 = 1;
            }
            new i74.d0(i16, null).j().K(new i74.j(tingAudioPushConfigLogic, false));
        }
        e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            UR_C8FE.UR_82F3(((k2) e2VarH0).getCppPointer());
        }
        ((e4) ((j9) n0.c(j9.class))).ma("foreground");
    }
}
