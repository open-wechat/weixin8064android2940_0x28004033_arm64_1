package fg1;

import android.content.SharedPreferences;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import hg1.t0;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import nt0.n8;
import rg0.j1;

/* loaded from: classes14.dex */
public class c0 implements zf1.m {

    /* renamed from: l */
    public static boolean f228956l;

    /* renamed from: m */
    public static boolean f228957m;

    /* renamed from: n */
    public static boolean f228958n;

    /* renamed from: o */
    public static boolean f228959o;

    /* renamed from: a */
    public LinkedList f228960a;

    /* renamed from: b */
    public zf1.b f228961b;

    /* renamed from: c */
    public ag1.s f228962c;

    /* renamed from: d */
    public final Set f228963d = new HashSet();

    /* renamed from: e */
    public boolean f228964e = false;

    /* renamed from: f */
    public long f228965f = 0;

    /* renamed from: g */
    public long f228966g = 0;

    /* renamed from: h */
    public final u0 f228967h = new u(this);

    /* renamed from: i */
    public final u0 f228968i = new v(this);

    /* renamed from: j */
    public final hg1.h f228969j = new x(this);

    /* renamed from: k */
    public final zf1.c f228970k = new b0(this);

    @Override // zf1.m
    public void a(int i16, long j16, long j17, int i17) {
        m2.j("MicroMsg.BackupPcServer", "setBackupSelectTimeData, timeMode[%d], startTime[%d], endTime[%d], contentType[%d]", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i17));
        if (i16 == 0) {
            j16 = 0;
            j17 = 0;
        }
        c.i();
        SharedPreferences.Editor editorEdit = zf1.f.d().edit();
        editorEdit.putInt("BACKUP_PC_CHOOSE_SELECT_TIME_MODE", i16);
        editorEdit.putInt("BACKUP_PC_CHOOSE_SELECT_CONTENT_TYPE", i17);
        editorEdit.putLong("BACKUP_PC_CHOOSE_SELECT_START_TIME", j16);
        editorEdit.putLong("BACKUP_PC_CHOOSE_SELECT_END_TIME", j17);
        editorEdit.apply();
    }

    @Override // zf1.m
    public void b(LinkedList linkedList) {
        this.f228960a = linkedList;
        c.i();
        SharedPreferences sharedPreferencesD = zf1.f.d();
        f228957m = sharedPreferencesD.getInt("BACKUP_PC_CHOOSE_SELECT_TIME_MODE", 0) == 1;
        this.f228965f = sharedPreferencesD.getLong("BACKUP_PC_CHOOSE_SELECT_START_TIME", 0L);
        this.f228966g = sharedPreferencesD.getLong("BACKUP_PC_CHOOSE_SELECT_END_TIME", 0L);
        f228956l = sharedPreferencesD.getInt("BACKUP_PC_CHOOSE_SELECT_CONTENT_TYPE", 0) == 1;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(linkedList == null ? -1 : linkedList.size());
        objArr[1] = Boolean.valueOf(f228957m);
        objArr[2] = Boolean.valueOf(f228956l);
        objArr[3] = Long.valueOf(this.f228965f);
        objArr[4] = Long.valueOf(this.f228966g);
        m2.j("MicroMsg.BackupPcServer", "setBackupChooseData users size[%d], isSelectTime[%b], isQuickBackup[%b], selectStartTime[%d], selectEndTime[%d]", objArr);
        n8.b().q().x(y2.USERINFO_BACKUP_PC_BACKUPING_BOOLEAN, Boolean.TRUE);
    }

    public void c(long j16) {
        m2.j("MicroMsg.BackupPcServer", "backupPcSendStartRequest", null);
        hg1.i.L(3, this.f228967h);
        t0 t0Var = new t0(c.i().f444534b);
        PLong pLong = new PLong();
        PLong pLong2 = new PLong();
        j1.i();
        zf1.l.e(0L, pLong, pLong2, j1.u().e());
        int i16 = f228956l ? 3 : ((Boolean) n8.b().q().m(y2.USERINFO_BACKUP_OLD_RECORDS_BOOLEAN, Boolean.FALSE)).booleanValue() ? 0 : 1;
        qg1.p pVarS = zf1.l.s(pLong2.value);
        Long lValueOf = Long.valueOf((c.i().m().g() / 1024) / 1024);
        String str = c.o().f228981j;
        qg1.q qVar = t0Var.f261438u;
        qVar.f336821e = 0L;
        qVar.f336822f = j16;
        qVar.f336823g = 0L;
        qVar.f336824h = pVarS;
        qVar.f336825i = lValueOf.longValue();
        qVar.f336826m = i16;
        qVar.f336827n = str;
        rg1.d.a("SessionId", str);
        m2.j("MicroMsg.BackupPcServer", "backupPcSendStartRequest sessionCount:%d, transferType:%d", Long.valueOf(j16), Integer.valueOf(i16));
        t0Var.P();
    }

    public void d(int i16, int i17) {
        long j16;
        ag1.s sVar = this.f228962c;
        if (sVar != null) {
            long j17 = sVar.f3071m;
            long jCurrentTimeMillis = j17 != 0 ? System.currentTimeMillis() - j17 : 0L;
            j = this.f228962c.f3070l / 1024;
            j16 = jCurrentTimeMillis;
        } else {
            j16 = 0;
        }
        long j18 = j16 / 1000;
        g0.INSTANCE.c(i16, Integer.valueOf(i17), Long.valueOf(j), Long.valueOf(j18), 1, Integer.valueOf(c.i().j().f228986o));
        m2.j("MicroMsg.BackupPcServer", "backupPcServerKvStat kvNum[%d], errcode[%d], backupDataSize[%d kb], backupCostTime[%d s]", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j), Long.valueOf(j18));
    }

    public void e(boolean z16) {
        m2.j("MicroMsg.BackupPcServer", "cancel, isSelf[%b], Caller:%s", Boolean.valueOf(z16), c4.a());
        f228958n = true;
        if (!z16) {
            c.i().j().d();
        }
        ag1.s sVar = this.f228962c;
        if (sVar != null) {
            sVar.a();
        }
        hg1.i.e0();
        hg1.i.f0();
        hg1.i.d0();
        c.i().g();
    }

    public void f(boolean z16) {
        m2.j("MicroMsg.BackupPcServer", "BackupPcServer init.", null);
        f228958n = false;
        this.f228964e = false;
        f228959o = z16;
        hg1.i.f261353i = this.f228969j;
        ag1.s sVar = this.f228962c;
        if (sVar != null) {
            sVar.a();
        }
        this.f228962c = new ag1.s(c.i(), 1, this.f228970k);
    }

    public void g(int i16) {
        ((b0) this.f228970k).D(i16);
    }
}
