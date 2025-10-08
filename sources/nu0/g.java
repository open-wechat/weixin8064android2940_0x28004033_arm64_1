package nu0;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.kc;

/* loaded from: classes14.dex */
public class g implements Runnable {

    /* renamed from: p */
    public static long f314716p;

    /* renamed from: m */
    public final String f314723m;

    /* renamed from: n */
    public final String f314724n;

    /* renamed from: d */
    public int f314717d = 0;

    /* renamed from: e */
    public f f314718e = null;

    /* renamed from: f */
    public d f314719f = new d();

    /* renamed from: g */
    public long f314720g = 0;

    /* renamed from: h */
    public long f314721h = 0;

    /* renamed from: i */
    public long f314722i = 0;

    /* renamed from: o */
    public boolean f314725o = false;

    public g() {
        this.f314723m = null;
        this.f314724n = null;
        String str = vj0.b.e() + "ProcessDetector";
        this.f314723m = str;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            this.f314724n = this.f314723m + "/mm";
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.s()) {
            this.f314724n = this.f314723m + "/push";
        }
    }

    public static long b() {
        if (f314716p == 0) {
            f314716p = x8.U(qy1.d.g().j("clicfg_android_process_detect_time", "5", false, true), 5L) * 60 * 1000;
        }
        return f314716p;
    }

    public final void a(long j16, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s.e.a(it.next());
            list.remove((Object) null);
        }
    }

    public final boolean c(StringBuilder sb6, List list, String str) {
        int i16 = 0;
        if (list.size() <= 0) {
            return false;
        }
        sb6.append(str);
        sb6.append("[");
        sb6.append(list.size());
        sb6.append("]");
        sb6.append(":");
        sb6.append("\n");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s.e.a(it.next());
            sb6.append("\t");
            sb6.append((Object) null);
            sb6.append("\n");
            i16++;
            if (i16 > 1000) {
                break;
            }
        }
        return true;
    }

    public void d() throws Throwable {
        List list;
        String str = this.f314724n;
        d dVar = this.f314719f;
        if (dVar == null || (list = dVar.f314685d) == null || ((CopyOnWriteArrayList) list).isEmpty()) {
            return;
        }
        try {
            c.b(this.f314719f, w6.L(str, false));
        } catch (Exception e16) {
            m2.e("MicroMsg.ActiveDetector.ProcessDetector", "%s,write exception:" + e16.getMessage(), str);
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str = this.f314724n;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        m2.j("MicroMsg.ActiveDetector.ProcessDetector", "#run, startMs = " + jCurrentThreadTimeMillis, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f314721h = jCurrentTimeMillis;
        this.f314722i = jCurrentTimeMillis;
        f fVar = new f();
        this.f314718e = fVar;
        int iMyPid = Process.myPid();
        long j16 = this.f314721h;
        long j17 = this.f314722i;
        int i16 = this.f314717d;
        fVar.f314709d = iMyPid;
        if (fVar.f314711f <= 0) {
            fVar.f314711f = j16;
            fVar.f314710e = kc.a();
        }
        fVar.f314712g = j17;
        fVar.f314713h = i16;
        if (((CopyOnWriteArrayList) this.f314719f.f314685d).isEmpty()) {
            try {
                long jL = w6.l(str);
                if (jL > 10485760) {
                    m2.e("MicroMsg.ActiveDetector.ProcessDetector", "%s size:%s exceed max(%s)", str, Long.valueOf(jL), 10485760L);
                    w6.h(str);
                } else {
                    d dVar = (d) c.a(w6.F(str));
                    if (dVar != null) {
                        dVar.d(this.f314719f.f314686e);
                        dVar.c(this.f314719f.f314687f);
                        dVar.a(dVar.f314688g, this.f314719f.f314688g);
                        dVar.a(dVar.f314689h, this.f314719f.f314689h);
                        dVar.a(dVar.f314690i, this.f314719f.f314690i);
                        dVar.a(dVar.f314691m, this.f314719f.f314691m);
                        dVar.a(dVar.f314692n, this.f314719f.f314692n);
                        dVar.a(dVar.f314693o, this.f314719f.f314693o);
                        dVar.a(dVar.f314694p, this.f314719f.f314694p);
                        dVar.a(dVar.f314695q, this.f314719f.f314695q);
                        dVar.a(dVar.f314696r, this.f314719f.f314696r);
                        dVar.a(dVar.f314697s, this.f314719f.f314697s);
                        dVar.a(dVar.f314698t, this.f314719f.f314698t);
                        dVar.a(dVar.f314699u, this.f314719f.f314699u);
                        dVar.a(dVar.f314700v, this.f314719f.f314700v);
                        dVar.a(dVar.f314701w, this.f314719f.f314701w);
                        dVar.a(dVar.f314702x, this.f314719f.f314702x);
                        dVar.a(dVar.f314703y, this.f314719f.f314703y);
                        dVar.a(dVar.f314704z, this.f314719f.f314704z);
                        dVar.a(dVar.A, this.f314719f.A);
                        dVar.a(dVar.B, this.f314719f.B);
                        dVar.a(dVar.C, this.f314719f.C);
                        this.f314719f = dVar;
                    }
                }
            } catch (Error e16) {
                e16.getMessage();
                w6.h(str);
            } catch (Exception e17) {
                m2.e("MicroMsg.ActiveDetector.ProcessDetector", "%s,read exception:" + e17.getMessage(), str);
                w6.h(str);
            }
        }
        d dVar2 = this.f314719f;
        if (dVar2 != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            List list = dVar2.f314685d;
            try {
                Iterator it = ((CopyOnWriteArrayList) list).iterator();
                while (it.hasNext()) {
                    f fVar2 = (f) it.next();
                    if (fVar2 == null) {
                        ((CopyOnWriteArrayList) list).remove(fVar2);
                    } else if (jCurrentTimeMillis2 - fVar2.f314712g < 259200000) {
                        break;
                    } else {
                        ((CopyOnWriteArrayList) list).remove(fVar2);
                    }
                }
                List list2 = dVar2.f314686e;
                Iterator it5 = ((CopyOnWriteArrayList) list2).iterator();
                while (it5.hasNext()) {
                    e eVar = (e) it5.next();
                    if (eVar == null) {
                        ((CopyOnWriteArrayList) list2).remove(eVar);
                    } else if (jCurrentTimeMillis2 - eVar.f314706e < 259200000) {
                        break;
                    } else {
                        ((CopyOnWriteArrayList) list2).remove(eVar);
                    }
                }
                List list3 = dVar2.f314687f;
                Iterator it6 = ((CopyOnWriteArrayList) list3).iterator();
                while (it6.hasNext()) {
                    e eVar2 = (e) it6.next();
                    if (eVar2 == null) {
                        ((CopyOnWriteArrayList) list3).remove(eVar2);
                    } else if (jCurrentTimeMillis2 - eVar2.f314706e < 259200000) {
                        break;
                    } else {
                        ((CopyOnWriteArrayList) list3).remove(eVar2);
                    }
                }
                a(jCurrentTimeMillis2, dVar2.f314688g);
                a(jCurrentTimeMillis2, dVar2.f314689h);
                a(jCurrentTimeMillis2, dVar2.f314690i);
                a(jCurrentTimeMillis2, dVar2.f314691m);
                a(jCurrentTimeMillis2, dVar2.f314692n);
                a(jCurrentTimeMillis2, dVar2.f314693o);
                a(jCurrentTimeMillis2, dVar2.f314694p);
                a(jCurrentTimeMillis2, dVar2.f314695q);
                a(jCurrentTimeMillis2, dVar2.f314696r);
                a(jCurrentTimeMillis2, dVar2.f314697s);
                a(jCurrentTimeMillis2, dVar2.f314698t);
                a(jCurrentTimeMillis2, dVar2.f314699u);
                a(jCurrentTimeMillis2, dVar2.f314700v);
                a(jCurrentTimeMillis2, dVar2.f314701w);
                a(jCurrentTimeMillis2, dVar2.f314702x);
                a(jCurrentTimeMillis2, dVar2.f314703y);
                a(jCurrentTimeMillis2, dVar2.f314704z);
                a(jCurrentTimeMillis2, dVar2.A);
                a(jCurrentTimeMillis2, dVar2.B);
                a(jCurrentTimeMillis2, dVar2.C);
            } catch (Exception e18) {
                m2.n("MicroMsg.ActiveDetector.ProcessDetector", e18, "check data exception.", new Object[0]);
            }
        }
        this.f314719f.b(this.f314718e);
        m2.j("MicroMsg.ActiveDetector.ProcessDetector", "exist process status data size:%s,send broadcast size:%s, receive broadcast size:%s", Integer.valueOf(((CopyOnWriteArrayList) this.f314719f.f314685d).size()), Integer.valueOf(((CopyOnWriteArrayList) this.f314719f.f314686e).size()), Integer.valueOf(((CopyOnWriteArrayList) this.f314719f.f314687f).size()));
        m2.j("MicroMsg.ActiveDetector.ProcessDetector", "start: %s", Boolean.valueOf(this.f314725o));
        long jA = kc.a();
        if (jA - r4.H("msg_about").getLong("last_print_process_info_time", 0L) >= 86400000) {
            r4 r4VarH = r4.H("msg_about");
            r4VarH.getClass();
            r4VarH.putLong("last_print_process_info_time", jA);
            d dVar3 = this.f314719f;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> ProcessInfo <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n");
            if (((CopyOnWriteArrayList) dVar3.f314685d).size() > 0) {
                sb6.append("processStatusList:\n");
                Iterator it7 = ((CopyOnWriteArrayList) dVar3.f314685d).iterator();
                int i17 = 0;
                while (it7.hasNext()) {
                    f fVar3 = (f) it7.next();
                    sb6.append("\t");
                    sb6.append(fVar3);
                    sb6.append("\n");
                    i17++;
                    if (i17 > 1000) {
                        break;
                    }
                }
            }
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) dVar3.f314686e;
            if (copyOnWriteArrayList.size() > 0) {
                sb6.append("sendInterProcessList:\n");
                Iterator it8 = copyOnWriteArrayList.iterator();
                int i18 = 0;
                while (it8.hasNext()) {
                    e eVar3 = (e) it8.next();
                    sb6.append("\t");
                    sb6.append(eVar3);
                    sb6.append("\n");
                    i18++;
                    if (i18 > 1000) {
                        break;
                    }
                }
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) dVar3.f314687f;
            if (copyOnWriteArrayList2.size() > 0) {
                sb6.append("receiveInterProcessList:\n");
                Iterator it9 = copyOnWriteArrayList2.iterator();
                int i19 = 0;
                while (it9.hasNext()) {
                    e eVar4 = (e) it9.next();
                    sb6.append("\t");
                    sb6.append(eVar4);
                    sb6.append("\n");
                    i19++;
                    if (i19 > 1000) {
                        break;
                    }
                }
            }
            sb6.append(">>>>>>>>>>>>>>>>>>>>> foreground <<<<<<<<<<<<<<<<<<<<<\n");
            c(sb6, dVar3.f314688g, "foregroundDelayed2sMsgList");
            c(sb6, dVar3.f314689h, "foregroundDelayed5sMsgList");
            c(sb6, dVar3.f314690i, "foregroundDelayed10sMsgList");
            c(sb6, dVar3.f314691m, "foregroundDelayed30sMsgList");
            c(sb6, dVar3.f314692n, "foregroundDelayed1minMsgList");
            c(sb6, dVar3.f314693o, "foregroundDelayed3minMsgList");
            c(sb6, dVar3.f314694p, "foregroundDelayed5minMsgList");
            c(sb6, dVar3.f314695q, "foregroundDelayed10minMsgList");
            c(sb6, dVar3.f314696r, "foregroundDelayed30minMsgList");
            c(sb6, dVar3.f314697s, "foregroundDelayed1hMsgList");
            sb6.append(">>>>>>>>>>>>>>>>>>>>> background <<<<<<<<<<<<<<<<<<<<<");
            sb6.append("\n");
            c(sb6, dVar3.f314698t, "backgroundDelayed2sMsgList");
            c(sb6, dVar3.f314699u, "backgroundDelayed5sMsgList");
            c(sb6, dVar3.f314700v, "backgroundDelayed10sMsgList");
            c(sb6, dVar3.f314701w, "backgroundDelayed30sMsgList");
            c(sb6, dVar3.f314702x, "backgroundDelayed1minMsgList");
            c(sb6, dVar3.f314703y, "backgroundDelayed3minMsgList");
            c(sb6, dVar3.f314704z, "backgroundDelayed5minMsgList");
            c(sb6, dVar3.A, "backgroundDelayed10minMsgList");
            c(sb6, dVar3.B, "backgroundDelayed30minMsgList");
            c(sb6, dVar3.C, "backgroundDelayed1hMsgList");
            sb6.append(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> END <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
            m2.j("MicroMsg.ActiveDetector.ProcessDetector", "printProcessInfoAndReport()\n" + ((Object) sb6), null);
        }
        while (x8.D0(qy1.d.g().j("clicfg_android_process_detect_sw", "1", false, true), "1") && this.f314725o && !Thread.currentThread().isInterrupted()) {
            m2.j("MicroMsg.ActiveDetector.ProcessDetector", "run() while:", null);
            try {
                int iMyPid2 = Process.myPid();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                f fVarA = this.f314718e.a(iMyPid2, this.f314722i, jCurrentTimeMillis3, this.f314717d);
                if (fVarA != null) {
                    m2.j("MicroMsg.ActiveDetector.ProcessDetector", "create process status:%s", fVarA);
                    this.f314718e = fVarA;
                    this.f314719f.b(fVarA);
                }
                List list4 = this.f314719f.f314686e;
                this.f314722i = jCurrentTimeMillis3;
                long j18 = this.f314720g;
                if (j18 <= 0 || jCurrentTimeMillis3 - j18 > 1200000) {
                    this.f314720g = jCurrentTimeMillis3;
                    d();
                    try {
                        Object[] objArr = new Object[1];
                        objArr[0] = this.f314718e;
                        m2.j("MicroMsg.ActiveDetector.ProcessDetector", "one 3*minute per log, current process status:%s", objArr);
                        try {
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = Integer.valueOf(((CopyOnWriteArrayList) this.f314719f.f314686e).size());
                            try {
                                objArr2[1] = Integer.valueOf(((CopyOnWriteArrayList) this.f314719f.f314687f).size());
                                m2.j("MicroMsg.ActiveDetector.ProcessDetector", "one 3*minute per log, send broadcast size:%s,receive broadcast size:%s", objArr2);
                            } catch (InterruptedException unused) {
                                m2.j("MicroMsg.ActiveDetector.ProcessDetector", "process detector thread interrupt.thread id:%s", Integer.valueOf(Process.myTid()));
                                Thread.currentThread().interrupt();
                                this.f314725o = false;
                            } catch (Exception e19) {
                                e = e19;
                                m2.e("MicroMsg.ActiveDetector.ProcessDetector", "exception,%s", e.getMessage());
                            }
                        } catch (InterruptedException unused2) {
                            m2.j("MicroMsg.ActiveDetector.ProcessDetector", "process detector thread interrupt.thread id:%s", Integer.valueOf(Process.myTid()));
                            Thread.currentThread().interrupt();
                            this.f314725o = false;
                        } catch (Exception e26) {
                            e = e26;
                            m2.e("MicroMsg.ActiveDetector.ProcessDetector", "exception,%s", e.getMessage());
                        }
                    } catch (InterruptedException unused3) {
                        m2.j("MicroMsg.ActiveDetector.ProcessDetector", "process detector thread interrupt.thread id:%s", Integer.valueOf(Process.myTid()));
                        Thread.currentThread().interrupt();
                        this.f314725o = false;
                    } catch (Exception e27) {
                        e = e27;
                        m2.e("MicroMsg.ActiveDetector.ProcessDetector", "exception,%s", e.getMessage());
                    }
                }
                long jB = b();
                m2.j("MicroMsg.ActiveDetector.ProcessDetector", "#run sleep, sleepMs = " + jB + ", costMs = " + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis), null);
                Thread.sleep(jB);
            } catch (InterruptedException unused4) {
            } catch (Exception e28) {
                e = e28;
            }
        }
        m2.j("MicroMsg.ActiveDetector.ProcessDetector", "#run end, costMs = " + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis), null);
    }
}
