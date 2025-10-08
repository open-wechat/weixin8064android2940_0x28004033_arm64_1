package nt0;

import android.database.Cursor;
import java.util.Map;

/* loaded from: classes7.dex */
public class j9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f314290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f314291e;

    public j9(k9 k9Var, Map map) {
        this.f314291e = k9Var;
        this.f314290d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i16 = 0;
        long j17 = 0;
        for (Map.Entry entry : this.f314290d.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Long) entry.getValue()).longValue();
            do {
                k9 k9Var = this.f314291e;
                int i17 = k9Var.f314301d;
                if (i17 < 200 && i17 > 30) {
                    k9Var.f314301d = j17 > 500 ? i17 - 5 : i17 + 5;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Cursor cursorM3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().m3(str, k9Var.f314301d, jLongValue);
                long createTime = 0;
                j16 = 0;
                while (cursorM3.moveToNext()) {
                    com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                    i8Var.convertFrom(cursorM3);
                    if (createTime < i8Var.getCreateTime()) {
                        createTime = i8Var.getCreateTime();
                    }
                    j16++;
                    g9.e(i8Var, true);
                }
                cursorM3.close();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (createTime > 0 && j16 > 0) {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().S0(str, createTime);
                    ((com.tencent.mm.plugin.fts.logic.h3) ((t7) bv4.n0.c(t7.class))).da(str, createTime);
                }
                i16 = (int) (i16 + j16);
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                j17 = jCurrentTimeMillis4 - jCurrentTimeMillis2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "summerdel deleteMsgByTalker:%s delCnt:%d curCnt:%d msgTimeDiff:%d(%d) run:[%d,%d,%d](%d)", com.tencent.mm.sdk.platformtools.x8.G1(str), Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(jLongValue - createTime), Long.valueOf(jLongValue), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis), Integer.valueOf(k9Var.f314301d));
            } while (j16 > 0);
            ph5.h hVar = (ph5.h) v55.m.f378945r;
            hVar.getClass();
            ph5.e eVar = new ph5.e(hVar);
            while (eVar.hasNext()) {
                v55.m mVar = (v55.m) eVar.next();
                if (mVar != v55.m.f378943p) {
                    v55.t tVar = v55.t.f378974a;
                    tVar.c(tVar.e(mVar, str, false, false, false), true);
                    tVar.c(tVar.e(mVar, str, true, false, false), true);
                }
            }
            ((com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).t0(str, 0L);
        }
    }
}
