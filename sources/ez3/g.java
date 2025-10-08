package ez3;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import ph5.c0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("enableUnreadDebug", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$Companion");
        boolean z16 = j1.u().d().r(y2.USERINFO_SNS_UNREAD_TIER_DEBUG_INT_SYNC, 0) == 2;
        SnsMethodCalculate.markEndTimeMs("enableUnreadDebug", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$Companion");
        return z16;
    }

    public final v b() {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("getDebugUnreadTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$Companion");
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        pz3.f fVar = (pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class);
        nz3.p pVarP3 = fVar.P3(4);
        nz3.p pVarP32 = fVar.P3(43);
        nz3.p pVarP33 = fVar.P3(44);
        nz3.p pVarP34 = fVar.P3(45);
        nz3.p pVarP35 = fVar.P3(46);
        nz3.p pVarP36 = fVar.P3(47);
        StringBuilder sb6 = new StringBuilder("pos4Info:");
        sb6.append(pVarP3 != null ? pVarP3.f1() : null);
        sb6.append(" 43:");
        sb6.append(pVarP32 != null ? pVarP32.f1() : null);
        sb6.append(" 44:");
        sb6.append(pVarP33 != null ? pVarP33.f1() : null);
        sb6.append(" 45:");
        sb6.append(pVarP34 != null ? pVarP34.f1() : null);
        sb6.append(" 46:");
        sb6.append(pVarP35 != null ? pVarP35.f1() : null);
        sb6.append(" 47:");
        sb6.append(pVarP36 != null ? pVarP36.f1() : null);
        m2.j("MicroMsg.Improve.UnreadUIC", sb6.toString(), null);
        String strF1 = pVarP3 != null ? pVarP3.f1() : "";
        String[] strArr = new String[5];
        strArr[0] = pVarP32 != null ? pVarP32.f1() : "";
        strArr[1] = pVarP33 != null ? pVarP33.f1() : "";
        strArr[2] = pVarP34 != null ? pVarP34.f1() : "";
        strArr[3] = pVarP35 != null ? pVarP35.f1() : "";
        strArr[4] = pVarP36 != null ? pVarP36.f1() : "";
        v vVar = new v(strF1, c0.d(strArr), new ArrayList());
        SnsMethodCalculate.markEndTimeMs("getDebugUnreadTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$Companion");
        return vVar;
    }
}
