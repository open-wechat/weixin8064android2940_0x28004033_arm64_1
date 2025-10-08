package kf3;

import bf3.i;
import bv4.n0;
import com.tencent.mm.plugin.priority.model.c2c.img.e;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.database.SQLiteStatement;
import nt0.g9;
import ql3.f;
import we3.n;
import wq4.ub;

/* loaded from: classes7.dex */
public class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final i8 f289113d;

    public b(i8 i8Var) {
        this.f289113d = i8Var;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.onC2CImgReceiveTask";
    }

    public final void b(i8 i8Var, int i16, int i17, double d16, int i18) {
        int i19;
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        if (nVar.f391485v != null) {
            n nVar2 = (n) n0.c(n.class);
            nVar2.requireAccountInitialized();
            nVar2.f391485v.getClass();
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            if (nVar3.f391478o.e(i8Var.getMsgId())) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "onImgReceive %d %s Update Status %d", Long.valueOf(i8Var.getMsgId()), i8Var.V0(), Integer.valueOf(i17));
                n nVar4 = (n) n0.c(n.class);
                nVar4.requireAccountInitialized();
                nVar4.f391478o.g(i8Var.getMsgId(), i16, i17);
                return;
            }
            f fVar = f.INSTANCE;
            fVar.idkeyStat(957L, 0L, 1L, false);
            if (ye3.a.b(i16, 8)) {
                fVar.idkeyStat(957L, 1L, 1L, false);
            }
            if (ye3.a.b(i16, 4)) {
                fVar.idkeyStat(957L, 2L, 1L, false);
            }
            if (ye3.a.b(i16, 2)) {
                fVar.idkeyStat(957L, 3L, 1L, false);
            }
            if (ye3.a.b(i16, 16)) {
                fVar.idkeyStat(957L, 4L, 1L, false);
            }
            if (ye3.a.b(i16, 1)) {
                i19 = 1;
                fVar.idkeyStat(957L, 5L, 1L, false);
            } else {
                i19 = 1;
            }
            if (ye3.a.b(i16, 32)) {
                fVar.idkeyStat(957L, 6L, 1L, false);
            }
            if (ye3.a.b(i16, 64)) {
                fVar.idkeyStat(957L, 7L, 1L, false);
            }
            if (ye3.a.b(i16, 128)) {
                fVar.idkeyStat(957L, 8L, 1L, false);
            }
            ub ubVar = new ub();
            ubVar.f411451d = i8Var.getMsgId();
            ubVar.f411452e = i8Var.V0();
            if (d3.E4(i8Var.V0())) {
                String strS = g9.s(i8Var.j());
                boolean z16 = x8.f182599a;
                if (strS == null) {
                    strS = "";
                }
                ubVar.f411453f = strS;
            } else {
                ubVar.f411453f = i8Var.V0();
            }
            ubVar.f411454g = i19;
            ubVar.f411455h = i8Var.getCreateTime();
            ubVar.f411456i = i16;
            ubVar.f411457m = i17;
            ubVar.f411458n = 0L;
            ubVar.f411459o = i8Var.P0();
            ubVar.f411460p = 0;
            ubVar.f411462r = d16;
            ubVar.f411463s = i18;
            n nVar5 = (n) n0.c(n.class);
            nVar5.requireAccountInitialized();
            e eVar = nVar5.f391478o;
            eVar.getClass();
            long j16 = ubVar.f411451d;
            SQLiteStatement sQLiteStatement = eVar.f144380b;
            sQLiteStatement.bindLong(i19, j16);
            sQLiteStatement.bindString(2, ubVar.f411452e);
            sQLiteStatement.bindString(3, ubVar.f411453f);
            sQLiteStatement.bindLong(4, ubVar.f411454g);
            sQLiteStatement.bindLong(5, ubVar.f411455h);
            sQLiteStatement.bindLong(6, ubVar.f411456i);
            sQLiteStatement.bindLong(7, ubVar.f411457m);
            sQLiteStatement.bindLong(8, ubVar.f411458n);
            sQLiteStatement.bindLong(9, ubVar.f411459o);
            sQLiteStatement.bindLong(10, ubVar.f411460p);
            sQLiteStatement.bindLong(11, ubVar.f411461q);
            sQLiteStatement.bindDouble(12, ubVar.f411462r);
            sQLiteStatement.bindLong(13, ubVar.f411463s);
            sQLiteStatement.execute();
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "onImgReceive %d %s Insert Res %d %d %.2f %d", Long.valueOf(i8Var.getMsgId()), i8Var.V0(), Integer.valueOf(i16), Integer.valueOf(i17), Double.valueOf(d16), Integer.valueOf(i18));
            i.c(3, ubVar.f411455h, i17, ubVar);
            if (d3.E4(i8Var.V0())) {
                n nVar6 = (n) n0.c(n.class);
                nVar6.requireAccountInitialized();
                nVar6.f391480q.k(ubVar.f411452e, "@all");
            }
            n nVar7 = (n) n0.c(n.class);
            nVar7.requireAccountInitialized();
            nVar7.f391480q.k(i8Var.V0(), ubVar.f411453f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02cb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kf3.b.run():void");
    }
}
