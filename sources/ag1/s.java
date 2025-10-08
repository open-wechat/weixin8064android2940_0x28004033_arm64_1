package ag1;

import android.content.SharedPreferences;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;
import nt0.n8;
import rd5.t0;

/* loaded from: classes14.dex */
public class s {

    /* renamed from: r */
    public static final r f3056r = new r();

    /* renamed from: s */
    public static long f3057s = 0;

    /* renamed from: t */
    public static long f3058t = 0;

    /* renamed from: b */
    public boolean f3060b;

    /* renamed from: c */
    public final zf1.c f3061c;

    /* renamed from: d */
    public final zf1.f f3062d;

    /* renamed from: e */
    public boolean f3063e;

    /* renamed from: f */
    public final int f3064f;

    /* renamed from: j */
    public f0 f3068j;

    /* renamed from: a */
    public final int f3059a = qy1.d.g().i("clicfg_backup_db_cache_size", 20971520, false, true);

    /* renamed from: g */
    public final AtomicLong f3065g = new AtomicLong(0);

    /* renamed from: h */
    public final e3 f3066h = new e3(true);

    /* renamed from: i */
    public final e3 f3067i = new e3(true);

    /* renamed from: k */
    public qg1.a f3069k = new qg1.a();

    /* renamed from: l */
    public long f3070l = 0;

    /* renamed from: m */
    public long f3071m = 0;

    /* renamed from: n */
    public final PLong f3072n = new PLong();

    /* renamed from: o */
    public final PLong f3073o = new PLong();

    /* renamed from: p */
    public boolean f3074p = false;

    /* renamed from: q */
    public final LinkedBlockingQueue f3075q = new LinkedBlockingQueue();

    public s(zf1.f fVar, int i16, zf1.c cVar) {
        this.f3060b = false;
        this.f3062d = fVar;
        this.f3064f = i16;
        this.f3061c = cVar;
        this.f3060b = false;
    }

    public void a() {
        m2.e("MicroMsg.BackupPackAndSend", "cancel, caller:%s", c4.a());
        this.f3060b = true;
        this.f3066h.c();
        this.f3065g.set(0L);
        r rVar = f3056r;
        rVar.f3051g = true;
        rVar.b();
        this.f3074p = false;
        this.f3075q.clear();
        f0 f0Var = this.f3068j;
        if (f0Var != null) {
            f0Var.f3012d.set(0);
        }
    }

    public void b(boolean z16) {
        m2.j("MicroMsg.BackupPackAndSend", "clearContinueBackupData.", null);
        int i16 = this.f3064f;
        if (i16 == 1) {
            n8.b().q().x(y2.USERINFO_BACKUP_PC_BACKUPING_BOOLEAN, Boolean.FALSE);
        } else if (i16 == 2) {
            n8.b().q().x(y2.USERINFO_BACKUP_MOVE_BACKUPING_BOOLEAN, Boolean.FALSE);
        }
        SharedPreferences.Editor editorEdit = zf1.f.d().edit();
        if (z16) {
            if (i16 == 1) {
                editorEdit.putInt("BACKUP_PC_CHOOSE_SELECT_TIME_MODE", 0);
                editorEdit.putInt("BACKUP_PC_CHOOSE_SELECT_CONTENT_TYPE", 0);
                editorEdit.putLong("BACKUP_PC_CHOOSE_SELECT_START_TIME", 0L);
                editorEdit.putLong("BACKUP_PC_CHOOSE_SELECT_END_TIME", 0L);
            } else if (i16 == 2) {
                editorEdit.putInt("BACKUP_MOVE_CHOOSE_SELECT_TIME_MODE", 0);
                editorEdit.putInt("BACKUP_MOVE_CHOOSE_SELECT_CONTENT_TYPE", 0);
                editorEdit.putLong("BACKUP_MOVE_CHOOSE_SELECT_START_TIME", 0L);
                editorEdit.putLong("BACKUP_MOVE_CHOOSE_SELECT_END_TIME", 0L);
            }
        }
        editorEdit.commit();
    }

    public void c(Runnable runnable) throws InterruptedException {
        try {
            this.f3075q.put(runnable);
            this.f3067i.c();
        } catch (InterruptedException unused) {
        }
        if (this.f3074p) {
            return;
        }
        this.f3074p = true;
        ((t0) t0.f344539d).p(new Runnable() { // from class: ag1.s$$c
            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f3085d;
                sVar.getClass();
                m2.j("MicroMsg.BackupPackAndSend", "packScene thread running", null);
                while (true) {
                    boolean z16 = sVar.f3074p;
                    LinkedBlockingQueue linkedBlockingQueue = sVar.f3075q;
                    if (!z16) {
                        m2.j("MicroMsg.BackupPackAndSend", "packScene thread end: packTagQueue.size:%d", Integer.valueOf(linkedBlockingQueue.size()));
                        return;
                    }
                    Runnable runnable2 = (Runnable) linkedBlockingQueue.poll();
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        e3 e3Var = sVar.f3067i;
                        e3Var.b();
                        e3Var.a(500L);
                    }
                }
            }
        });
    }

    public void d(LinkedList linkedList, int i16, boolean z16, boolean z17) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(linkedList == null ? -1 : linkedList.size());
        objArr[1] = Boolean.valueOf(z16);
        objArr[2] = Boolean.valueOf(z17);
        m2.j("MicroMsg.BackupPackAndSend", "startBackup, backupSessionList size[%d], isOnlyText[%b], isPcMigrate[%b]", objArr);
        this.f3063e = z17;
        if (this.f3064f == 1 && f3057s == 0) {
            f3057s = System.currentTimeMillis();
        }
        dg1.b.f211097c = z17;
        long jCurrentTimeMillis = System.currentTimeMillis();
        hg1.i.f261357p.b();
        ((t0) t0.f344539d).p(new t(this, linkedList, z16, jCurrentTimeMillis));
    }
}
