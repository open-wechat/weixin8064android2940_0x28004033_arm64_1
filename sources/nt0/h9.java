package nt0;

import android.database.Cursor;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class h9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f314249d = 100;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f314250e;

    public h9(Map map) {
        this.f314250e = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Iterator it;
        Class<r53.i3> cls;
        long j16;
        g9.f314232c = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "summerdel checkUnfinishedDeleteMsgTask run currentThread[%s, %d] talkers size:%s", Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId()), Integer.valueOf(this.f314250e.size()));
        Class<r53.i3> cls2 = r53.i3.class;
        long j17 = 0;
        if (this.f314250e.containsKey("")) {
            g9.b(((Long) this.f314250e.get("")).longValue(), 2);
            this.f314250e.remove("");
            ((com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(cls2))).ma()).t0("", 0L);
        }
        Iterator it5 = this.f314250e.entrySet().iterator();
        while (it5.hasNext()) {
            Map.Entry entry = (Map.Entry) it5.next();
            String str = (String) entry.getKey();
            long jLongValue = ((Long) entry.getValue()).longValue();
            if (jLongValue > j17) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j18 = j17;
                int i16 = 0;
                while (true) {
                    int i17 = this.f314249d;
                    if (i17 < 200 && i17 > 30) {
                        this.f314249d = j18 > 500 ? i17 - 5 : i17 + 5;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Cursor cursorM3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(cls2))).Ka().m3(str, this.f314249d, jLongValue);
                    long createTime = 0;
                    long j19 = 0;
                    while (cursorM3.moveToNext()) {
                        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                        i8Var.convertFrom(cursorM3);
                        if (createTime < i8Var.getCreateTime()) {
                            createTime = i8Var.getCreateTime();
                        }
                        j19++;
                        g9.e(i8Var, false);
                        it5 = it5;
                    }
                    it = it5;
                    cursorM3.close();
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (createTime > 0 && j19 > 0) {
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(cls2))).Ka().S0(str, createTime);
                        ((com.tencent.mm.plugin.fts.logic.h3) ((t7) bv4.n0.c(t7.class))).da(str, createTime);
                    }
                    cls = cls2;
                    i16 = (int) (i16 + j19);
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    long j26 = jCurrentTimeMillis4 - jCurrentTimeMillis2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "summerdel checkUnfinishedDeleteMsgTask:%s delCnt:%d curCnt:%d msgTimeDiff:%d(%d) run:[%d,%d,%d](%d)", com.tencent.mm.sdk.platformtools.x8.G1(str), Integer.valueOf(i16), Long.valueOf(j19), Long.valueOf(jLongValue - createTime), Long.valueOf(jLongValue), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), Long.valueOf(j26), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis), Integer.valueOf(this.f314249d));
                    j16 = 0;
                    if (j19 <= 0) {
                        break;
                    }
                    j18 = j26;
                    cls2 = cls;
                    it5 = it;
                }
                ((com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(cls))).ma()).t0(str, 0L);
            } else {
                it = it5;
                cls = cls2;
                j16 = j17;
            }
            cls2 = cls;
            j17 = j16;
            it5 = it;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "Done checkUnfinishedDeleteMsgTask", null);
        g9.f314232c = false;
    }
}
