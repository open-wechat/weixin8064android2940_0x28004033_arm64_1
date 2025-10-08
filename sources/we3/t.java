package we3;

import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.wcdb.database.SQLiteStatement;
import d30.c0;
import qp4.m1;
import sn0.g0;
import wq4.ub;

/* loaded from: classes7.dex */
public class t extends kf3.a {

    /* renamed from: d, reason: collision with root package name */
    public final long f391504d;

    /* renamed from: e, reason: collision with root package name */
    public final String f391505e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f391506f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f391507g;

    public t(x xVar, long j16, String str, boolean z16, boolean z17) {
        this.f391504d = j16;
        this.f391505e = str;
        this.f391506f = z16;
        this.f391507g = z17;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.onC2CImgDownloadedTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8VarCh = g0.ch(this.f391505e, this.f391504d);
        long createTime = i8VarCh.getCreateTime();
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        if (createTime <= nVar.f391476m) {
            m2.j("MicroMsg.Priority.PriorityService", "onC2CImgDownloaded time condition not support %s", m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, i8VarCh.getCreateTime() / 1000));
            return;
        }
        n nVar2 = (n) n0.c(n.class);
        nVar2.requireAccountInitialized();
        if (nVar2.f391485v != null) {
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            nVar3.f391485v.getClass();
            if (!this.f391506f) {
                if (this.f391507g) {
                    m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "updateStatus download cancel %d", Long.valueOf(i8VarCh.getMsgId()));
                    n nVar4 = (n) n0.c(n.class);
                    nVar4.requireAccountInitialized();
                    nVar4.f391478o.f(i8VarCh.getMsgId(), 1);
                } else {
                    m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "updateStatus download fail %d", Long.valueOf(i8VarCh.getMsgId()));
                    n nVar5 = (n) n0.c(n.class);
                    nVar5.requireAccountInitialized();
                    nVar5.f391478o.f(i8VarCh.getMsgId(), 4);
                }
                ql3.f.INSTANCE.idkeyStat(957L, 32L, 1L, false);
                return;
            }
            n nVar6 = (n) n0.c(n.class);
            nVar6.requireAccountInitialized();
            ub ubVarC = nVar6.f391478o.c(i8VarCh.getMsgId());
            if (ubVarC == null) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "sender img %d", Long.valueOf(i8VarCh.getMsgId()));
                return;
            }
            if (ubVarC.f411457m == 3) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "already auto download msgid %d", Long.valueOf(i8VarCh.getMsgId()));
                return;
            }
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(957L, 20L, 1L, false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            e0 e0VarN2 = c2.ya().N2(i8VarCh.V0(), ubVarC.f411459o);
            ubVarC.f411460p = e0VarN2.f66879d;
            bf3.i.c(1, jCurrentTimeMillis, 0, ubVarC);
            ((bf3.e) ((jp1.s) n0.c(jp1.s.class))).ga(1L, ubVarC.f411459o, ubVarC.f411452e, bf3.i.b(ubVarC.f411462r), ff3.k.f228714a.f(i8VarCh.G).f228709b, r7.f228710c, i8VarCh.getCreateTime());
            n nVar7 = (n) n0.c(n.class);
            nVar7.requireAccountInitialized();
            com.tencent.mm.plugin.priority.model.c2c.img.e eVar = nVar7.f391478o;
            long j16 = ubVarC.f411451d;
            int i16 = e0VarN2.f66879d;
            SQLiteStatement sQLiteStatement = eVar.f144385g;
            sQLiteStatement.bindLong(1, jCurrentTimeMillis);
            sQLiteStatement.bindLong(2, 3);
            sQLiteStatement.bindLong(3, i16);
            sQLiteStatement.bindLong(4, j16);
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgStorage", "updateStatusAndDownloadTime %d res %d %d %d", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), 3);
            if (ye3.a.b(ubVarC.f411456i, 1)) {
                fVar.idkeyStat(957L, 21L, 1L, false);
                fVar.idkeyStat(957L, 22L, e0VarN2.f66879d, false);
            }
            if (ye3.a.b(ubVarC.f411456i, 8)) {
                fVar.idkeyStat(957L, 23L, 1L, false);
                fVar.idkeyStat(957L, 24L, e0VarN2.f66879d, false);
            }
            if (ye3.a.b(ubVarC.f411456i, 2) || ye3.a.b(ubVarC.f411456i, 4)) {
                fVar.idkeyStat(957L, 25L, 1L, false);
                fVar.idkeyStat(957L, 26L, e0VarN2.f66879d, false);
            }
            if (ye3.a.b(ubVarC.f411456i, 16)) {
                fVar.idkeyStat(957L, 27L, 1L, false);
                fVar.idkeyStat(957L, 28L, e0VarN2.f66879d, false);
            }
            if (ye3.a.b(ubVarC.f411456i, 32)) {
                fVar.idkeyStat(957L, 29L, 1L, false);
                fVar.idkeyStat(957L, 30L, e0VarN2.f66879d, false);
            }
            if (ye3.a.b(ubVarC.f411456i, 64)) {
                fVar.idkeyStat(957L, 33L, 1L, false);
                fVar.idkeyStat(957L, 34L, e0VarN2.f66879d, false);
            }
            if (ye3.a.b(ubVarC.f411456i, 128)) {
                fVar.idkeyStat(957L, 35L, 1L, false);
                fVar.idkeyStat(957L, 36L, e0VarN2.f66879d, false);
            }
        }
    }
}
