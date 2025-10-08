package h90;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.global.RepairerConfigFindMoreReddotHasSetConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import nt0.w1;
import r53.i3;
import wq4.jd4;

@cv4.b
/* loaded from: classes8.dex */
public final class e1 extends bv4.w implements i90.w0 {

    /* renamed from: d, reason: collision with root package name */
    public long f260068d;

    public boolean aa() {
        return (w1.i() & 8) != 8;
    }

    public boolean da() {
        return (w1.i() & 32) != 32;
    }

    public boolean fa() {
        return (w1.i() & 128) != 128;
    }

    public boolean ga() {
        return (w1.i() & 2) != 2;
    }

    public void ma(boolean z16) {
        if (!((w1.i() & 1) == 1) || kotlin.jvm.internal.o.b(v55.c1.f378898a.c(new RepairerConfigFindMoreReddotHasSetConfig()), 1)) {
            this.f260068d = w1.i();
            Object objL = rg0.j1.u().d().l(68384, null);
            boolean zM1 = x8.m1(objL instanceof Boolean ? (Boolean) objL : null, true);
            m2.j("MicorMsg.SettingFindMoreReddotService", "syncSnsReddot: " + zM1, null);
            sa(zM1, 2L);
            boolean zO = rg0.j1.u().d().o(y2.USERINFO_FINDER_ENABLE_SHOW_ENTRANCE_REDDOT_BOOLEAN_SYNC, true);
            m2.j("MicorMsg.SettingFindMoreReddotService", "finderInitState = " + zO, null);
            boolean zO2 = rg0.j1.u().d().o(y2.USERINFO_FINDER_NEAR_BY_ENABLE_SHOW_ENTRANCE_REDDOT_BOOLEAN_SYNC, true);
            m2.j("MicorMsg.SettingFindMoreReddotService", "initNearByState = " + zO2, null);
            boolean zO3 = rg0.j1.u().d().o(y2.USERINFO_FINDER_LIVE_ENABLE_SHOW_ENTRANCE_REDDOT_BOOLEAN_SYNC, true);
            m2.j("MicorMsg.SettingFindMoreReddotService", "isEnableShowFinderLiveEntranceRedDot = " + zO3, null);
            sa(zO, 8L);
            sa(zO2, 8192L);
            sa(zO3, 32L);
            m2.j("MicorMsg.SettingFindMoreReddotService", "syncDefaultReddot", null);
            sa(true, 128L);
            sa(true, 512L);
            sa(true, 2048L);
            sa(true, 131072L);
            if (this.f260068d == 0) {
                m2.j("MicorMsg.SettingFindMoreReddotService", "checkReddotSync but skip", null);
                return;
            }
            sa(false, 1L);
            m2.j("MicorMsg.SettingFindMoreReddotService", "checkReddotSync sync = " + this.f260068d, null);
            rg0.j1.u().d().w(147458, Long.valueOf(this.f260068d));
        }
        if (z16 || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_data_report_app_event_monitor_type, 0) == 1) {
            String strJ = rg0.j1.b().j();
            if (r4.H("MMKV_HAS_SYNC_FINDMORE").f(strJ)) {
                m2.j("MicorMsg.SettingFindMoreReddotService", "checkSyncOplog " + strJ + " already SyncOplog", null);
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ph5.c0.i(1L, 2L, 8L, 32L, 128L, 512L, 2048L, 8192L, 131072L).iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                linkedHashMap.put(Long.valueOf(jLongValue), Long.valueOf(jLongValue & w1.i()));
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                long jLongValue2 = ((Number) entry.getKey()).longValue();
                long jLongValue3 = ((Number) entry.getValue()).longValue();
                jd4 jd4Var = new jd4();
                jd4Var.f402289d = jLongValue2;
                jd4Var.f402290e = jLongValue3;
                ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(75, jd4Var));
                m2.j("MicorMsg.SettingFindMoreReddotService", "SyncOplog switch " + jLongValue2 + ' ' + jLongValue3, null);
            }
            r4.H("MMKV_HAS_SYNC_FINDMORE").putInt(strJ, 1);
        }
    }

    public final void sa(boolean z16, long j16) {
        long j17;
        m2.j("MicorMsg.SettingFindMoreReddotService", "switch ext change : open = " + z16 + " item value = " + j16, null);
        if (z16) {
            j17 = (~j16) & this.f260068d;
        } else {
            j17 = this.f260068d | j16;
        }
        this.f260068d = j17;
        rg0.j1.u().d().w(147458, Long.valueOf(this.f260068d));
    }
}
