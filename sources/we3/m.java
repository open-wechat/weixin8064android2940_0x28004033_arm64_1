package we3;

import android.content.ContentValues;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.coremedia.TimeUtil;
import gl.l1;
import java.util.Calendar;
import java.util.Iterator;
import lt4.h0;
import lt4.i0;
import nt0.kc;
import ph5.c0;
import qp4.m1;
import r53.i3;
import rg0.j1;
import xu4.a0;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f391475d;

    public m(n nVar, j jVar) {
        this.f391475d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1VarA;
        r6[] r6VarArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_PRIORITY_DB_VERSION_INT;
        int i16 = 0;
        int iR = r2VarD.r(y2Var, 0);
        if (iR != 7) {
            m2.j("MicroMsg.Priority.PluginPriority", "New DB FILE %d %d", Integer.valueOf(iR), 7);
            j1.i();
            w6.h(new r6(j1.u().h(), "MicroMsgPriority.db").o());
            j1.u().d().x(y2Var, 7);
        }
        n nVar = this.f391475d;
        j1.i();
        nVar.f391477n = new bf3.h(j1.u().h());
        n nVar2 = this.f391475d;
        nVar2.f391476m = nVar2.f391477n.e(16777217L, 0L);
        n nVar3 = this.f391475d;
        if (nVar3.f391476m == 0) {
            nVar3.f391476m = System.currentTimeMillis();
            n nVar4 = this.f391475d;
            nVar4.f391477n.i(16777217L, nVar4.f391476m);
        }
        m2.j("MicroMsg.Priority.PluginPriority", "install priority time %s", m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, this.f391475d.f391476m / 1000));
        n nVar5 = this.f391475d;
        nVar5.f391478o = new com.tencent.mm.plugin.priority.model.c2c.img.e(nVar5.f391477n);
        n nVar6 = this.f391475d;
        nVar6.f391479p = new ef3.f(nVar6.f391477n);
        n nVar7 = this.f391475d;
        nVar7.f391480q = new com.tencent.mm.plugin.priority.model.c2c.img.f(nVar7.f391477n);
        n nVar8 = this.f391475d;
        nVar8.f391481r = new ef3.g(nVar8.f391477n);
        n nVar9 = this.f391475d;
        nVar9.f391482s = new df3.d(nVar9.f391477n);
        n nVar10 = this.f391475d;
        nVar10.f391483t = new df3.c(nVar10.f391477n);
        this.f391475d.f391484u = new bf3.l();
        n nVar11 = this.f391475d;
        nVar11.f391485v = new com.tencent.mm.plugin.priority.model.c2c.img.d();
        nVar11.f391486w = new ef3.e();
        nVar11.f391488y = new com.tencent.mm.plugin.priority.model.c2c.img.c();
        n nVar12 = this.f391475d;
        nVar12.f391489z = new ef3.d();
        nVar12.f391487x = new df3.b();
        jf3.e.f279650m.a();
        n nVar13 = this.f391475d;
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(jf3.e.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(jf3.e.class);
        }
        nVar13.A = (jf3.b) ((jf3.e) c1VarA).C3(jf3.b.class);
        jf3.b bVar = this.f391475d.A;
        bVar.getClass();
        i0 i0Var = l1.f250686u;
        ContentValues contentValues = new ContentValues();
        contentValues.put("Status", (Integer) 1);
        lt4.c1 c1VarJ = i0Var.j(contentValues);
        c1VarJ.f300459c = l1.f250690y.i(2);
        m2.j("MicroMsg.C2CPreDownloadStorage", "c2c pre download update downloading msg count : " + c1VarJ.a().f(bVar.f182664g.L2()), null);
        jf3.b bVar2 = this.f391475d.A;
        bVar2.getClass();
        long j16 = 1209600000;
        h0 h0VarX = l1.C.x(Long.valueOf(kc.c() - 1209600000));
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.f300486a;
        lt4.e eVar = (lt4.e) h0VarX;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        kotlin.jvm.internal.o.g(table, "table");
        jt4.b bVar3 = bVar2.f182664g;
        ht4.i0 i0VarL2 = bVar3.L2();
        m2.j("MicroMsg.C2CPreDownloadStorage", "delete old pre download msg, res:" + (i0VarL2 != null ? i0VarL2.delete(table, strC, strArrE) : -1), null);
        if (i0VarL2 instanceof a0) {
            m2.j("MicroMsg.C2CPreDownloadStorage", "vacuum old pre download msg, res:" + ((a0) i0VarL2).f427745b.x(), null);
        }
        long jC = kc.c() - 1209600000;
        i0 i0Var2 = gl.m1.f250853g;
        i0Var2.getClass();
        h0 h0VarX2 = gl.m1.f250854h.x(Long.valueOf(jC));
        if (i0Var2 instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table2 = i0Var2.f300486a;
        lt4.e eVar2 = (lt4.e) h0VarX2;
        String strC2 = eVar2.c();
        String[] strArrE2 = eVar2.e();
        kotlin.jvm.internal.o.g(table2, "table");
        ht4.i0 i0VarL22 = bVar3.L2();
        if (i0VarL22 != null) {
            i0VarL22.delete(table2, strC2, strArrE2);
        }
        bv4.m mVarC = n0.c(if3.k.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ug0.o oVar = (ug0.o) mVarC;
        if (!ug0.g.class.isAssignableFrom(if3.m.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA2 = new androidx.lifecycle.j1(oVar.getViewModel(), new ug0.e(oVar)).a(if3.m.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        if3.m mVar = (if3.m) ((ug0.g) c1VarA2);
        long jC2 = kc.c();
        if (Math.abs(jC2 - System.currentTimeMillis()) > 3600000) {
            m2.s("MicroMsg.PreloadMediaMoveFSC", "system time maybe error", null);
        } else {
            Iterator it = c0.i(1, 2, 3, 4).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                r6[] r6VarArrE = new r6(mVar.I3(iIntValue)).E();
                if (r6VarArrE != null) {
                    int length = r6VarArrE.length;
                    while (i16 < length) {
                        r6 r6Var = r6VarArrE[i16];
                        if (jC2 - r6Var.y() > j16) {
                            r6Var.l();
                            StringBuilder sb6 = new StringBuilder("delete expired type ");
                            sb6.append(iIntValue);
                            sb6.append(": ");
                            sb6.append(r6Var.getName());
                            sb6.append(",  ");
                            r6VarArr = r6VarArrE;
                            sb6.append(r6Var.y());
                            m2.j("MicroMsg.PreloadMediaMoveFSC", sb6.toString(), null);
                        } else {
                            r6VarArr = r6VarArrE;
                        }
                        i16++;
                        r6VarArrE = r6VarArr;
                        j16 = 1209600000;
                    }
                    i16 = 0;
                }
            }
        }
        this.f391475d.B = new gf3.j();
        alive();
        bf3.l lVar = this.f391475d.f391484u;
        lVar.getClass();
        m2.j("MicroMsg.Priority.PriorityTaskRunner", "start tick", null);
        bf3.k kVar = lVar.f15070b;
        if (kVar != null) {
            kVar.sendEmptyMessageDelayed(2, 5000L);
        }
        bf3.k kVar2 = lVar.f15070b;
        if (kVar2 != null) {
            kVar2.sendEmptyMessage(0);
        }
        long jE = this.f391475d.f391477n.e(16777218L, -1L);
        long j17 = Calendar.getInstance().get(5);
        if (j17 != jE) {
            String str = String.format("%d,%d", Long.valueOf(x8.k1((Long) j1.u().d().m(y2.USERINFO_AUTOGETBIG_IMG_CURRENT_LONG, null), 0L)), Long.valueOf(x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ChatImgAutoDownloadMax"), 0)));
            m2.j("MicroMsg.Priority.PriorityReportLogic", "report16341 %s", str);
            ql3.f.INSTANCE.kvStat(16341, str);
            this.f391475d.f391477n.i(16777218L, j17);
        }
        ((u1) ((i3) j1.s(i3.class))).Ka().s0(this.f391475d.C, null);
        com.tencent.mm.plugin.priority.model.c2c.img.e eVar3 = this.f391475d.f391478o;
        eVar3.getClass();
        eVar3.f144379a.d(String.format("DELETE FROM %s WHERE createtime < ?", "C2CMsgAutoDownloadRes"), new String[]{String.valueOf(System.currentTimeMillis() - 7776000000L)});
        this.f391475d.f391484u.a(new kf3.c());
        m2.j("MicroMsg.Priority.PluginPriority", "Init Priority Use Time %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
