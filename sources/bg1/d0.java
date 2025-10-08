package bg1;

import android.content.SharedPreferences;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import hg1.r0;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import nt0.n8;
import rg0.j1;
import tq4.lf;
import vn.w0;

/* loaded from: classes14.dex */
public class d0 implements zf1.m {

    /* renamed from: s */
    public static boolean f15397s;

    /* renamed from: t */
    public static boolean f15398t;

    /* renamed from: a */
    public LinkedList f15399a;

    /* renamed from: b */
    public ag1.s f15400b;

    /* renamed from: g */
    public int f15405g;

    /* renamed from: h */
    public int f15406h;

    /* renamed from: q */
    public byte[] f15415q;

    /* renamed from: c */
    public long f15401c = 0;

    /* renamed from: d */
    public long f15402d = 0;

    /* renamed from: e */
    public boolean f15403e = false;

    /* renamed from: f */
    public int f15404f = 0;

    /* renamed from: i */
    public boolean f15407i = false;

    /* renamed from: j */
    public boolean f15408j = false;

    /* renamed from: k */
    public int f15409k = 0;

    /* renamed from: l */
    public final Set f15410l = new HashSet();

    /* renamed from: m */
    public final hg1.h f15411m = new x(this);

    /* renamed from: n */
    public final zf1.c f15412n = new z(this);

    /* renamed from: o */
    public final hg1.g f15413o = new a0(this);

    /* renamed from: p */
    public final r0 f15414p = new b0(this);

    /* renamed from: r */
    public final e0 f15416r = new e0(new c0(this), d.i().e());

    @Override // zf1.m
    public void a(int i16, long j16, long j17, int i17) {
        m2.j("MicroMsg.BackupMoveServer", "setBakupSelectTimeData, timeMode[%d], startTime[%d], endTime[%d], contentType[%d]", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i17));
        if (i16 == 0) {
            j16 = 0;
            j17 = 0;
        }
        d.i();
        SharedPreferences.Editor editorEdit = zf1.f.d().edit();
        editorEdit.putInt("BACKUP_MOVE_CHOOSE_SELECT_TIME_MODE", i16);
        editorEdit.putLong("BACKUP_MOVE_CHOOSE_SELECT_START_TIME", j16);
        editorEdit.putLong("BACKUP_MOVE_CHOOSE_SELECT_END_TIME", j17);
        editorEdit.putInt("BACKUP_MOVE_CHOOSE_SELECT_CONTENT_TYPE", i17);
        editorEdit.commit();
    }

    @Override // zf1.m
    public void b(LinkedList linkedList) {
        this.f15399a = new LinkedList();
        if (x8.L0(linkedList)) {
            d.i();
            this.f15399a.addAll(zf1.f.d().getStringSet("BACKUP_SELECT_SESSION_LIST", new HashSet()));
        } else {
            d.i();
            SharedPreferences.Editor editorEdit = zf1.f.d().edit();
            HashSet hashSet = new HashSet();
            hashSet.addAll(linkedList);
            editorEdit.putStringSet("BACKUP_SELECT_SESSION_LIST", hashSet);
            editorEdit.commit();
            this.f15399a.addAll(hashSet);
        }
        d.i();
        if (zf1.f.d().getInt("BACKUP_MOVE_CHOOSE_SELECT_TIME_MODE", 0) == 1) {
            f15398t = true;
        } else {
            f15398t = false;
        }
        d.i();
        this.f15401c = zf1.f.d().getLong("BACKUP_MOVE_CHOOSE_SELECT_START_TIME", 0L);
        d.i();
        this.f15402d = zf1.f.d().getLong("BACKUP_MOVE_CHOOSE_SELECT_END_TIME", 0L);
        d.i();
        if (zf1.f.d().getInt("BACKUP_MOVE_CHOOSE_SELECT_CONTENT_TYPE", 0) == 1) {
            f15397s = true;
        } else {
            f15397s = false;
        }
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(linkedList == null ? -1 : linkedList.size());
        objArr[1] = Long.valueOf(this.f15401c);
        objArr[2] = Long.valueOf(this.f15402d);
        objArr[3] = Boolean.valueOf(f15397s);
        m2.j("MicroMsg.BackupMoveServer", "setBakupChooseData users size[%d], selectStartTime[%d], selectEndTime[%d], isQuickBackup[%b]", objArr);
        n8.b().q().x(y2.USERINFO_BACKUP_MOVE_BACKUPING_BOOLEAN, Boolean.TRUE);
    }

    public void c(zf1.e eVar) {
        synchronized (this.f15410l) {
            ((HashSet) this.f15410l).add(eVar);
        }
    }

    public void d() {
        qg1.d dVar = new qg1.d();
        dVar.f336739d = d.i().f444534b;
        try {
            m2.j("MicroMsg.BackupMoveServer", "backupSendCancelRequest.", null);
            hg1.i.W(dVar.toByteArray(), 5);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupMoveServer", e16, "buf to BackupCancelRequest err.", new Object[0]);
        }
    }

    public void e(boolean z16) {
        m2.e("MicroMsg.BackupMoveServer", "cancel BackupMoveServer CANCEL, Caller:%s", c4.a());
        if (!z16) {
            d();
        }
        ag1.s sVar = this.f15400b;
        if (sVar != null) {
            sVar.a();
        }
        m2.j("MicroMsg.BackupMoveServer", "cancel , notifyall.", null);
        hg1.i.e0();
        hg1.i.f0();
        d.i().g();
    }

    public void f(boolean z16) {
        if (z16) {
            int i16 = this.f15409k;
            if (i16 == 1) {
                f15398t = false;
                f15397s = false;
                this.f15401c = 0L;
                this.f15402d = 0L;
            } else if (i16 == 2) {
                f15398t = false;
                this.f15401c = 0L;
                this.f15402d = 0L;
            } else if (i16 == 3) {
                f15397s = false;
            }
        }
        d.i().f();
        qg1.z zVar = new qg1.z();
        zVar.f336882d = 0;
        zVar.f336884f = d.i().f444534b;
        zVar.f336886h = 3;
        zVar.f336883e = 0;
        zVar.f336887i = this.f15404f;
        zVar.f336885g = new com.tencent.mm.protobuf.g(rj.p.c(d.i().f444536d.getBytes(), zf1.f.f444531h));
        if (x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ChattingRecordsKvstatDisable"), 0) == 0) {
            zVar.f336888m = 1 | zVar.f336888m;
        }
        zVar.f336888m = zVar.f336888m | 2 | 4;
        try {
            m2.j("MicroMsg.BackupMoveServer", "continueAuth send authSuccessResp.", null);
            hg1.i.X(zVar.toByteArray(), 2, this.f15406h);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupMoveServer", e16, "continueAuth buf to PACKET_TYPE_AUTHENTICATE_RESPONSE err.", new Object[0]);
        }
    }

    public void g() {
        m2.j("MicroMsg.BackupMoveServer", "startRequestNotify receive start request.", null);
        this.f15403e = false;
        d.i().e().f444539a = 12;
        boolean z16 = x8.f182599a;
        h(12);
        ig1.f.f().c();
        LinkedList linkedList = this.f15399a;
        if (linkedList == null) {
            return;
        }
        m2.j("MicroMsg.BackupMoveServer", "transfer conversation size:%d", Integer.valueOf(linkedList.size()));
        qg1.r rVar = new qg1.r();
        rVar.f336828d = d.i().f444534b;
        rVar.f336829e = this.f15399a.size();
        rVar.f336830f = d.i().l().g();
        rVar.f336831g = 0;
        rVar.f336832h = this.f15407i ? 1 : 0;
        if (f15397s) {
            rVar.f336835n = 3;
        }
        qg1.p pVar = new qg1.p();
        pVar.f336813d = w0.k();
        pVar.f336814e = Build.MANUFACTURER;
        pVar.f336815f = w0.m();
        pVar.f336816g = "Android";
        pVar.f336817h = Build.VERSION.RELEASE;
        int i16 = lf.f366626g;
        pVar.f336818i = i16;
        pVar.f336819m = 0L;
        m2.j("MicroMsg.BackupMoveServer", "startRequestNotify generalinfo wechatversion:%s", Integer.valueOf(i16));
        rVar.f336834m = pVar;
        try {
            hg1.i.X(rVar.toByteArray(), 4, this.f15405g);
            long j16 = this.f15401c;
            long j17 = this.f15402d;
            m2.j("MicroMsg.BackupMoveServer", "backupSendRequestSession sessionName[%d], startTime[%d], endTime[%d]", Integer.valueOf(this.f15399a.size()), Long.valueOf(j16), Long.valueOf(j17));
            qg1.l lVar = new qg1.l();
            lVar.f336800d = this.f15399a;
            lVar.f336801e = new LinkedList();
            Iterator it = this.f15399a.iterator();
            while (it.hasNext()) {
                lVar.f336801e.add(Long.valueOf(j16));
                lVar.f336801e.add(Long.valueOf(j17));
            }
            try {
                m2.j("MicroMsg.BackupMoveServer", "backupSendRequestSession, chooseConvNames size:%d", Integer.valueOf(this.f15399a.size()));
                hg1.i.W(lVar.toByteArray(), 11);
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupMoveServer", e16, "backupSendRequestSession BackupRequestSession parse req failed.", new Object[0]);
            }
        } catch (IOException e17) {
            m2.e("MicroMsg.BackupMoveServer", "startRequestNotify prase startResp error!!", null);
            m2.n("MicroMsg.BackupMoveServer", e17, "", new Object[0]);
        }
    }

    public void h(int i16) {
        ((z) this.f15412n).D(i16);
    }
}
