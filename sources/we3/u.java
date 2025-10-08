package we3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.wcdb.database.SQLiteStatement;
import qp4.m1;
import wq4.ub;

/* loaded from: classes7.dex */
public class u extends kf3.a {

    /* renamed from: d, reason: collision with root package name */
    public final i8 f391508d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f391509e;

    public u(x xVar, i8 i8Var, boolean z16) {
        this.f391508d = i8Var;
        this.f391509e = z16;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.onC2CImgOpenTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = this.f391508d;
        long createTime = i8Var.getCreateTime();
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        if (createTime <= nVar.f391476m) {
            m2.j("MicroMsg.Priority.PriorityService", "onC2CImgOpen time condition not support %s", m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, i8Var.getCreateTime() / 1000));
            return;
        }
        n nVar2 = (n) n0.c(n.class);
        nVar2.requireAccountInitialized();
        if (nVar2.f391485v != null) {
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            nVar3.f391485v.getClass();
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(957L, 10L, 1L, false);
            n nVar4 = (n) n0.c(n.class);
            nVar4.requireAccountInitialized();
            ub ubVarC = nVar4.f391478o.c(i8Var.getMsgId());
            int i16 = 1;
            if (i8Var.J0() == 1) {
                return;
            }
            bf3.i.f(i8Var, this.f391509e);
            if (ubVarC == null) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "This Image Sender is Me", null);
                fVar.idkeyStat(957L, 13L, 1L, false);
                return;
            }
            if (ubVarC.f411461q > 0) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "onImgOpen img already use %d", Long.valueOf(i8Var.getMsgId()));
                return;
            }
            ubVarC.f411461q = System.currentTimeMillis();
            n nVar5 = (n) n0.c(n.class);
            nVar5.requireAccountInitialized();
            com.tencent.mm.plugin.priority.model.c2c.img.e eVar = nVar5.f391478o;
            long msgId = i8Var.getMsgId();
            long j16 = ubVarC.f411461q;
            SQLiteStatement sQLiteStatement = eVar.f144386h;
            sQLiteStatement.bindLong(1, j16);
            sQLiteStatement.bindLong(2, msgId);
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgStorage", "updateOpenTime %d res %d %d", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), Long.valueOf(msgId), Long.valueOf(j16));
            if (d3.E4(i8Var.V0())) {
                n nVar6 = (n) n0.c(n.class);
                nVar6.requireAccountInitialized();
                nVar6.f391480q.l(ubVarC.f411452e, "@all");
            }
            n nVar7 = (n) n0.c(n.class);
            nVar7.requireAccountInitialized();
            nVar7.f391480q.l(ubVarC.f411452e, ubVarC.f411453f);
            int i17 = ubVarC.f411457m;
            if (i17 == 3) {
                fVar.idkeyStat(957L, 14L, 1L, false);
            } else if (i17 == 2) {
                fVar.idkeyStat(957L, 16L, 1L, false);
                i16 = 3;
            } else {
                i16 = 4;
                if (i17 == 4) {
                    fVar.idkeyStat(957L, 17L, 1L, false);
                } else {
                    i16 = 5;
                    if (i17 == 5) {
                        fVar.idkeyStat(957L, 18L, 1L, false);
                    } else {
                        fVar.idkeyStat(957L, 15L, 1L, false);
                        i16 = 2;
                    }
                }
            }
            bf3.i.c(2, ubVarC.f411461q, i16, ubVarC);
        }
    }
}
