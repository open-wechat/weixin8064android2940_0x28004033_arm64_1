package com.tencent.mm.plugin.fts;

import android.os.Process;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.database.SQLiteConstraintException;
import com.tencent.wcdb.database.SQLiteDatabaseCorruptException;
import com.tencent.wcdb.database.SQLiteDiskIOException;
import com.tencent.wcdb.database.SQLiteException;
import java.util.Locale;
import java.util.concurrent.PriorityBlockingQueue;

/* loaded from: classes15.dex */
public class m0 extends Thread implements c0 {

    /* renamed from: d */
    public int f129526d;

    /* renamed from: e */
    public int f129527e;

    /* renamed from: f */
    public final PriorityBlockingQueue f129528f;

    /* renamed from: g */
    public volatile boolean f129529g;

    /* renamed from: h */
    public fs2.c f129530h;

    /* renamed from: i */
    public boolean f129531i;

    public m0() {
        super("SearchDaemon");
        this.f129526d = 0;
        this.f129527e = Integer.MAX_VALUE;
        this.f129528f = new PriorityBlockingQueue();
        this.f129529g = false;
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public boolean a() {
        return isAlive();
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void b() {
        m2.j("MicroMsg.FTS.SearchTaskThread", "***** FTSTaskDaemon clear all task.", null);
        this.f129528f.clear();
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public synchronized void c(boolean z16) {
        int i16;
        if (this.f129531i == z16) {
            return;
        }
        this.f129531i = z16;
        if (this.f129527e >= 0 && isAlive() && (i16 = this.f129526d) != 0) {
            int i17 = this.f129531i ? 10 : 0;
            try {
                Process.setThreadPriority(i16, i17);
                m2.j("MicroMsg.FTS.SearchTaskThread", "*** Switch priority: ".concat(this.f129531i ? "foreground" : "background"), null);
            } catch (SecurityException e16) {
                m2.n("MicroMsg.FTS.SearchTaskThread", e16, "setLowPriorityMode failed, tid=%d, p=%d", Integer.valueOf(this.f129526d), Integer.valueOf(i17));
            }
        }
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void d(fs2.c cVar) {
        cVar.n();
        this.f129528f.remove(cVar);
        if (this.f129530h == cVar) {
            interrupt();
        }
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void e(fs2.c cVar) {
        if (this.f129529g) {
            m2.e("MicroMsg.FTS.SearchTaskThread", "***** postTask was ignored since mQuitRequested flag was set.", null);
            ((d0) ((es2.z) n0.c(es2.z.class))).lb("PostTaskWhenQuit");
            return;
        }
        int priority = cVar.getPriority();
        this.f129528f.put(cVar);
        if (this.f129530h == null) {
            f(priority);
        } else if (priority < this.f129527e) {
            interrupt();
            f(priority);
        }
    }

    public final synchronized void f(int i16) {
        if (this.f129527e != i16 && isAlive()) {
            if (i16 < 0 && this.f129527e >= 0) {
                Process.setThreadPriority(this.f129526d, -8);
            } else if (i16 >= 0 && this.f129527e < 0) {
                Process.setThreadPriority(this.f129526d, this.f129531i ? 10 : 0);
            }
            this.f129527e = i16;
        }
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public synchronized void quit() {
        m2.j("MicroMsg.FTS.SearchTaskThread", "***** FTSTaskDaemon thread was quitting.", null);
        this.f129528f.clear();
        this.f129530h = null;
        this.f129529g = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Exception e16;
        fs2.c cVar;
        String name;
        String str;
        int size;
        this.f129526d = Process.myTid();
        while (true) {
            try {
                try {
                    Thread.interrupted();
                } catch (Exception e17) {
                    e16 = e17;
                    cVar = null;
                    name = null;
                }
                if (this.f129529g) {
                    e.a();
                    this.f129530h = null;
                    this.f129526d = 0;
                    return;
                }
                this.f129530h = null;
                cVar = (fs2.c) this.f129528f.take();
                if (cVar != null) {
                    try {
                        this.f129530h = cVar;
                        f(cVar.getPriority());
                        name = cVar.getName();
                        try {
                            if (x8.K0(name)) {
                                name = cVar.toString();
                            }
                            cVar.h();
                            es2.p.e(cVar.k(), cVar.f233040g);
                            es2.p.f(cVar.k(), cVar.f233040g);
                            if ((cVar.f233041h & 1) > 0) {
                                long j16 = cVar.f233040g;
                                if (j16 > 1000 && j16 < 3600000) {
                                    es2.p.e(27, j16);
                                    es2.p.f(27, cVar.f233040g);
                                }
                            }
                            if (cVar instanceof fs2.s) {
                                fs2.s sVar = (fs2.s) cVar;
                                str = String.format(Locale.CHINA, "[%s][Request=%s][Result=%s] Done, %dms", name, sVar.f233105n.toString(), sVar.f233106o.toString(), Long.valueOf(cVar.f233040g));
                                size = sVar.f233106o.f233130e.size();
                            } else {
                                str = String.format(Locale.CHINA, "[%s] Done, %dms", name, Long.valueOf(cVar.f233040g));
                                size = 0;
                            }
                            es2.p.g(cVar.k(), cVar.f233040g, size);
                            String strL = cVar.l();
                            if (!x8.K0(strL)) {
                                str = str + " " + strL;
                            }
                            String strJ = cVar.j();
                            if (!x8.K0(strJ)) {
                                str = str + " " + strJ;
                            }
                            m2.j("MicroMsg.FTS.SearchTaskThread", str, null);
                        } catch (Exception e18) {
                            e16 = e18;
                            if (cVar != null) {
                                if (e16 instanceof InterruptedException) {
                                    if (!cVar.m()) {
                                        this.f129528f.put(cVar);
                                    }
                                    m2.j("MicroMsg.FTS.SearchTaskThread", "[%s][cancelled:%b] interruputed! %dms", name, Boolean.valueOf(cVar.m()), Long.valueOf(cVar.f233040g));
                                } else if (e16 instanceof q) {
                                    m2.j("MicroMsg.FTS.SearchTaskThread", "stop task and do nothing", null);
                                } else if (e16 instanceof SQLiteDatabaseCorruptException) {
                                    m2.n("MicroMsg.FTS.SearchTaskThread", e16, "[%s] failed with exception.\n", name);
                                    ((d0) ((es2.z) n0.c(es2.z.class))).Sa();
                                    ((d0) ((es2.z) n0.c(es2.z.class))).lb("SQLiteDatabaseCorruptException");
                                } else if (e16 instanceof SQLiteConstraintException) {
                                    m2.n("MicroMsg.FTS.SearchTaskThread", e16, "[%s] failed with exception.\n", name);
                                    ((d0) ((es2.z) n0.c(es2.z.class))).Sa();
                                    ((d0) ((es2.z) n0.c(es2.z.class))).lb("SQLiteConstraintException");
                                } else if (e16 instanceof fs2.y) {
                                    m2.n("MicroMsg.FTS.SearchTaskThread", e16, "[%s] failed with exception.\n", name);
                                    ((d0) ((es2.z) n0.c(es2.z.class))).lb("SearchFeatureException");
                                } else if (e16 instanceof SQLiteDiskIOException) {
                                    m2.n("MicroMsg.FTS.SearchTaskThread", e16, "[%s] failed with exception.\n", name);
                                    ((d0) ((es2.z) n0.c(es2.z.class))).lb("SQLiteDiskIOException");
                                } else if (e16 instanceof NullPointerException) {
                                    m2.n("MicroMsg.FTS.SearchTaskThread", e16, "[%s] failed with exception.\n", name);
                                    ((d0) ((es2.z) n0.c(es2.z.class))).lb("NullPointerException");
                                } else if (e16 instanceof SQLiteException) {
                                    m2.n("MicroMsg.FTS.SearchTaskThread", e16, "[%s] failed with exception.\n", name);
                                    if (e16.getMessage() == null || !e16.getMessage().contains("the connection is read-only")) {
                                        ((d0) ((es2.z) n0.c(es2.z.class))).lb("SQLiteException");
                                    } else {
                                        ((d0) ((es2.z) n0.c(es2.z.class))).lb("SQLiteExceptionReadOnly");
                                    }
                                } else {
                                    m2.n("MicroMsg.FTS.SearchTaskThread", e16, "[%s] failed with exception.\n", name);
                                    ((d0) ((es2.z) n0.c(es2.z.class))).lb("OtherException");
                                }
                            }
                            e.a();
                            this.f129530h = null;
                        }
                    } catch (Exception e19) {
                        e16 = e19;
                        name = null;
                    }
                }
                e.a();
                this.f129530h = null;
            } catch (Throwable th6) {
                e.a();
                this.f129530h = null;
                throw th6;
            }
        }
    }
}
