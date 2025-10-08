package il0;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import fl0.s1;
import fl0.u0;
import fl0.u1;
import fl0.v3;
import fl0.w3;
import gl0.m;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import oh5.g;
import ph5.r0;
import rg.e2;
import rg.p2;
import sg.i;
import sg.l;

/* loaded from: classes11.dex */
public final class a extends i {

    /* renamed from: a, reason: collision with root package name */
    public static final a f270796a = new a();

    @Override // sg.i, sg.j
    public void b(boolean z16) {
        m2.j("MicroMsg.BatteryResetAccMonitor", "#onFlushing: " + z16, null);
        u1 u1Var = u1.f231191a;
        m2.j("MicroMsg.BinderTracker", "#saveStats", null);
        u0 u0VarG = u1Var.g();
        if (u0VarG.f231188a) {
            u0VarG.c().lock(new s1(u0VarG));
        }
        w3 w3Var = w3.f231231a;
        if (w3Var.b()) {
            m2.j("MicroMsg.NetworkTracker", "#saveStats", null);
            w3Var.a().lock(v3.f231214d);
        }
    }

    @Override // sg.i, sg.j
    public void d() {
        m2.j("MicroMsg.BatteryResetAccMonitor", "#onBatteryReset", null);
        StringBuilder sb6 = new StringBuilder("clearTaskStats, size=");
        p2 p2Var = p2.f345366a;
        g gVar = p2.f345368c;
        sb6.append(((List) gVar.getValue()).size());
        m2.j("MicroMsg.BatteryResetAccMonitor", sb6.toString(), null);
        for (e2 e2Var : (List) gVar.getValue()) {
            e2Var.d();
            e2Var.f();
        }
        if (a3.s()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jSa = ((m) ((l) n0.c(l.class))).sa();
            m2.j("MicroMsg.BatteryResetAccMonitor", "marking new lastBatteryResetTimeStampMs: last=" + jSa + ", new=" + jCurrentTimeMillis + ", delta=" + ((jSa > 0 ? jCurrentTimeMillis - jSa : -1L) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) + "min", null);
            r4.G().putLong("batt_last_charged_r2", jCurrentTimeMillis);
            m2.j("MicroMsg.BatteryResetAccMonitor", "clear acc stats of mmkv", null);
            r4.H("full-charge-proc-life-stats.bin").clear();
            m2.j("MicroMsg.BatteryResetAccMonitor", "clear acc stats of sp", null);
            Context context = a3.f181960a;
            Set<String> stringSet = context.getSharedPreferences("acc-proc-life-stats.sp", 4).getStringSet("processList", r0.f327433d);
            if (stringSet != null) {
                Iterator<T> it = stringSet.iterator();
                while (it.hasNext()) {
                    context.getSharedPreferences("full-charge-proc-life-cpu-stats.sp." + yh.i.h((String) it.next()), 4).edit().clear().commit();
                }
            }
        }
    }
}
