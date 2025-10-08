package kf3;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.priority.model.c2c.img.e;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.o3;
import com.tencent.wcdb.database.SQLiteStatement;
import ef3.f;
import gl.l1;
import kotlin.jvm.internal.o;
import lt4.h0;
import lt4.i0;
import lt4.v;
import r53.i3;
import rg0.j1;
import we3.n;

/* loaded from: classes7.dex */
public class d extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f289114d;

    public d(String str) {
        this.f289114d = str;
    }

    @Override // kf3.a
    public String a() {
        return "PriorityDeleteContactTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        String userName = this.f289114d;
        if (o3VarFa.n(userName, true).u2()) {
            m2.j("MicroMsg.Priority.PriorityDeleteContactTask", "%s is Contact", userName);
            return;
        }
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        e eVar = nVar.f391478o;
        eVar.f144382d.bindString(1, userName);
        m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgStorage", "delete %d img %s", Integer.valueOf(eVar.f144381c.executeUpdateDelete()), userName);
        n nVar2 = (n) n0.c(n.class);
        nVar2.requireAccountInitialized();
        SQLiteStatement sQLiteStatement = nVar2.f391480q.f23406e;
        sQLiteStatement.bindString(1, userName);
        m2.j("MicroMsg.Priority.C2CMsgBaseUsageStorage", "delete %d img usage %s", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), userName);
        n nVar3 = (n) n0.c(n.class);
        nVar3.requireAccountInitialized();
        f fVar = nVar3.f391479p;
        fVar.f220881d.bindString(1, userName);
        m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileStorage", "delete %d file %s", Integer.valueOf(fVar.f220880c.executeUpdateDelete()), userName);
        n nVar4 = (n) n0.c(n.class);
        nVar4.requireAccountInitialized();
        SQLiteStatement sQLiteStatement2 = nVar4.f391481r.f23406e;
        sQLiteStatement2.bindString(1, userName);
        m2.j("MicroMsg.Priority.C2CMsgBaseUsageStorage", "delete %d img usage %s", Integer.valueOf(sQLiteStatement2.executeUpdateDelete()), userName);
        n nVar5 = (n) n0.c(n.class);
        nVar5.requireAccountInitialized();
        df3.c cVar = nVar5.f391483t;
        cVar.getClass();
        cVar.f210932a.d(String.format("DELETE FROM %s WHERE chat = ?", "C2CChatUsageResult"), new String[]{userName});
        n nVar6 = (n) n0.c(n.class);
        nVar6.requireAccountInitialized();
        df3.d dVar = nVar6.f391482s;
        dVar.getClass();
        dVar.f210933a.d(String.format("DELETE FROM %s WHERE chat = ?", "C2CChatUsage"), new String[]{userName});
        n nVar7 = (n) n0.c(n.class);
        nVar7.requireAccountInitialized();
        jf3.b bVar = nVar7.A;
        bVar.getClass();
        o.g(userName, "userName");
        i0 i0Var = l1.f250686u;
        i0Var.getClass();
        h0 h0VarJ = l1.f250689x.j(userName);
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        lt4.e eVar2 = (lt4.e) h0VarJ;
        String strC = eVar2.c();
        String[] strArrE = eVar2.e();
        String table = i0Var.f300486a;
        o.g(table, "table");
        ht4.i0 i0VarL2 = bVar.f182664g.L2();
        m2.j("MicroMsg.C2CPreDownloadStorage", "deleteByMsgUserName >> userName:" + userName + ", result:" + (i0VarL2 != null ? i0VarL2.delete(table, strC, strArrE) : -1), null);
    }
}
