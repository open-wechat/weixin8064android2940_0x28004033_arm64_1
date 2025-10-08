package com.tencent.mm.plugin.dbbackup;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.q3;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.repair.DBDumpUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import nt0.n8;
import rg0.j1;

/* loaded from: classes10.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r6 f91433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f91434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f91435f;

    public a0(e0 e0Var, r6 r6Var, String str, a aVar) {
        this.f91433d = r6Var;
        this.f91434e = str;
        this.f91435f = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // java.lang.Runnable
    public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
        ?? DoRecoveryDb;
        int i16;
        try {
            Thread.sleep(200L);
        } catch (InterruptedException unused) {
        }
        String strH = j1.u().h();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strH);
        r6 r6Var = this.f91433d;
        sb6.append(r6Var.getName().replace(".db", "temp.db"));
        String string = sb6.toString();
        m2.j("MicroMsg.SubCoreDBBackup", "temp db path is %s", string);
        z7 z7VarA = z7.a(string);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarJ = r6Var.J();
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarJ.a() && z2VarO.a()) {
            try {
                z2VarO.f199952a.v(z2VarO.f199953b, z2VarJ.f199952a, z2VarJ.f199953b);
            } catch (IOException unused2) {
            }
        }
        String str2 = strH + "sqlTemp.sql";
        List listAsList = Arrays.asList("getcontactinfo", "contact", "contact_ext", "ContactCmdBuf", "rcontact", "img_flag", "userinfo");
        int[] iArr = new int[1];
        long jCurrentTimeMillis = System.currentTimeMillis();
        xu4.a0 a0VarT = n8.b().t();
        String str3 = this.f91434e;
        z zVar = new z(this, iArr);
        if (a0VarT.z()) {
            DoRecoveryDb = DBDumpUtil.doRecoveryDb(a0VarT.f427745b.f427814a, string, str3, str2, listAsList, null, zVar, true);
        } else {
            String str4 = a0VarT.f427744a;
            boolean z16 = x8.f182599a;
            m2.e(str4, "DB IS CLOSED ! {%s}", new c4());
            DoRecoveryDb = 0;
        }
        if (DoRecoveryDb != 0) {
            ((k8) n8.b().v()).getClass();
            j1.i();
            j1.u().d().w(348167, 1);
            ((q3) n8.b().s()).P();
            n8.b().v().getClass();
            ((k8) n8.b().v()).Hb();
            i16 = 12;
        } else {
            i16 = 15;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(181L, i16, 1L, true);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        m2.j("MicroMsg.SubCoreDBBackup", "execute %d sql and last %d", Integer.valueOf(iArr[0]), Long.valueOf(jCurrentTimeMillis2));
        g0Var.c(11224, Integer.valueOf((int) DoRecoveryDb), iArr, Long.valueOf(jCurrentTimeMillis2));
        j1.e().o();
        a aVar = this.f91435f;
        if (aVar != null) {
            aVar.onResult(DoRecoveryDb == 0 ? -1 : 0);
        }
    }
}
