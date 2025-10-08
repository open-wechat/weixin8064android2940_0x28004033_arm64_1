package com.tencent.matrix.batterycanary.monitor.feature;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$ProcessInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import vi.j;
import yg.d3;
import yg.o2;
import yg.p2;
import yg.x2;
import yg.y2;

/* loaded from: classes11.dex */
public class JiffiesMonitorFeature$JiffiesSnapshot extends d3 {

    /* renamed from: d, reason: collision with root package name */
    public int f33971d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f33972e;

    /* renamed from: f, reason: collision with root package name */
    public String f33973f;

    /* renamed from: g, reason: collision with root package name */
    public x2 f33974g;

    /* renamed from: h, reason: collision with root package name */
    public y2 f33975h;

    /* renamed from: i, reason: collision with root package name */
    public x2 f33976i;

    /* renamed from: j, reason: collision with root package name */
    public y2 f33977j;

    /* renamed from: com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot$1, reason: invalid class name */
    class AnonymousClass1 extends o2 {
        public AnonymousClass1(JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot, JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot2, JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot3) {
            super(jiffiesMonitorFeature$JiffiesSnapshot2, jiffiesMonitorFeature$JiffiesSnapshot3);
        }

        @Override // yg.o2
        public d3 a() {
            boolean z16;
            boolean z17;
            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = new JiffiesMonitorFeature$JiffiesSnapshot(null);
            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot2 = (JiffiesMonitorFeature$JiffiesSnapshot) this.f436475b;
            jiffiesMonitorFeature$JiffiesSnapshot.f33971d = jiffiesMonitorFeature$JiffiesSnapshot2.f33971d;
            jiffiesMonitorFeature$JiffiesSnapshot.f33972e = jiffiesMonitorFeature$JiffiesSnapshot2.f33972e;
            jiffiesMonitorFeature$JiffiesSnapshot.f33973f = jiffiesMonitorFeature$JiffiesSnapshot2.f33973f;
            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot3 = (JiffiesMonitorFeature$JiffiesSnapshot) this.f436474a;
            jiffiesMonitorFeature$JiffiesSnapshot.f33974g = p2.a(jiffiesMonitorFeature$JiffiesSnapshot3.f33974g, jiffiesMonitorFeature$JiffiesSnapshot2.f33974g);
            jiffiesMonitorFeature$JiffiesSnapshot.f33976i = p2.a(jiffiesMonitorFeature$JiffiesSnapshot3.f33976i, jiffiesMonitorFeature$JiffiesSnapshot2.f33976i);
            jiffiesMonitorFeature$JiffiesSnapshot.f33975h = y2.b();
            if (jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (ThreadJiffiesSnapshot threadJiffiesSnapshot : jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a) {
                    long jLongValue = ((Long) threadJiffiesSnapshot.f436542a).longValue();
                    Iterator it = jiffiesMonitorFeature$JiffiesSnapshot3.f33975h.f436550a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z17 = true;
                            break;
                        }
                        ThreadJiffiesSnapshot threadJiffiesSnapshot2 = (ThreadJiffiesSnapshot) it.next();
                        if (threadJiffiesSnapshot2.f33979c.equals(threadJiffiesSnapshot.f33979c) && threadJiffiesSnapshot2.f33978b == threadJiffiesSnapshot.f33978b) {
                            jLongValue = ((Long) p2.a(threadJiffiesSnapshot2, threadJiffiesSnapshot).f436542a).longValue();
                            z17 = false;
                            break;
                        }
                    }
                    if (jLongValue > 0) {
                        ThreadJiffiesSnapshot threadJiffiesSnapshot3 = new ThreadJiffiesSnapshot(Long.valueOf(jLongValue));
                        threadJiffiesSnapshot3.f33978b = threadJiffiesSnapshot.f33978b;
                        threadJiffiesSnapshot3.f33979c = threadJiffiesSnapshot.f33979c;
                        threadJiffiesSnapshot3.f33981e = threadJiffiesSnapshot.f33981e;
                        threadJiffiesSnapshot3.f33980d = z17;
                        arrayList.add(threadJiffiesSnapshot3);
                    }
                }
                if (arrayList.size() > 0) {
                    Collections.sort(arrayList, new Comparator<ThreadJiffiesSnapshot>(this) { // from class: com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature.JiffiesSnapshot.1.1
                        @Override // java.util.Comparator
                        public int compare(ThreadJiffiesSnapshot threadJiffiesSnapshot4, ThreadJiffiesSnapshot threadJiffiesSnapshot5) {
                            long jLongValue2 = ((Long) threadJiffiesSnapshot4.f436542a).longValue() - ((Long) threadJiffiesSnapshot5.f436542a).longValue();
                            if (jLongValue2 == 0) {
                                return 0;
                            }
                            return jLongValue2 > 0 ? -1 : 1;
                        }
                    });
                    y2 y2Var = new y2();
                    y2Var.f436550a = arrayList;
                    jiffiesMonitorFeature$JiffiesSnapshot.f33975h = y2Var;
                }
            }
            if (jiffiesMonitorFeature$JiffiesSnapshot3.f33975h.f436550a.size() > 0) {
                List listEmptyList = Collections.emptyList();
                for (ThreadJiffiesSnapshot threadJiffiesSnapshot4 : jiffiesMonitorFeature$JiffiesSnapshot3.f33975h.f436550a) {
                    Iterator it5 = jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z16 = true;
                            break;
                        }
                        if (((ThreadJiffiesSnapshot) it5.next()).f33978b == threadJiffiesSnapshot4.f33978b) {
                            z16 = false;
                            break;
                        }
                    }
                    if (z16) {
                        if (listEmptyList.isEmpty()) {
                            listEmptyList = new ArrayList();
                        }
                        listEmptyList.add(threadJiffiesSnapshot4);
                    }
                }
                if (!listEmptyList.isEmpty()) {
                    y2 y2Var2 = new y2();
                    y2Var2.f436550a = listEmptyList;
                    jiffiesMonitorFeature$JiffiesSnapshot.f33977j = y2Var2;
                }
            }
            return jiffiesMonitorFeature$JiffiesSnapshot;
        }
    }

    public static class ThreadJiffiesEntry extends x2 {

        /* renamed from: b, reason: collision with root package name */
        public int f33978b;

        /* renamed from: c, reason: collision with root package name */
        public String f33979c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f33980d;

        /* renamed from: e, reason: collision with root package name */
        public String f33981e;

        public ThreadJiffiesEntry(Long l16) {
            super(l16);
        }

        @Override // yg.x2
        public Number a(Number number) {
            return Long.valueOf(((Long) this.f436542a).longValue() - ((Long) number).longValue());
        }
    }

    @Deprecated
    public static class ThreadJiffiesSnapshot extends ThreadJiffiesEntry {
        public static ThreadJiffiesSnapshot c(JiffiesMonitorFeature$ProcessInfo.ThreadInfo threadInfo) {
            try {
                threadInfo.a();
                ThreadJiffiesSnapshot threadJiffiesSnapshot = new ThreadJiffiesSnapshot(Long.valueOf(threadInfo.f33990e));
                threadJiffiesSnapshot.f33979c = threadInfo.f33988c;
                threadJiffiesSnapshot.f33981e = threadInfo.f33989d;
                threadJiffiesSnapshot.f33978b = threadInfo.f33987b;
                threadJiffiesSnapshot.f33980d = true;
                return threadJiffiesSnapshot;
            } catch (IOException e16) {
                j.d("Matrix.battery.JiffiesMonitorFeature", e16, "parseThreadJiffies fail", new Object[0]);
                return null;
            }
        }
    }

    public /* synthetic */ JiffiesMonitorFeature$JiffiesSnapshot(JiffiesMonitorFeature$1 jiffiesMonitorFeature$1) {
        this();
    }

    public static JiffiesMonitorFeature$JiffiesSnapshot b(JiffiesMonitorFeature$ProcessInfo jiffiesMonitorFeature$ProcessInfo, boolean z16) {
        JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = new JiffiesMonitorFeature$JiffiesSnapshot();
        jiffiesMonitorFeature$JiffiesSnapshot.f33971d = jiffiesMonitorFeature$ProcessInfo.f33982a;
        jiffiesMonitorFeature$JiffiesSnapshot.f33973f = jiffiesMonitorFeature$ProcessInfo.f33983b;
        int i16 = 0;
        long jLongValue = 0;
        if (z16) {
            try {
                jiffiesMonitorFeature$ProcessInfo.b();
                jLongValue = jiffiesMonitorFeature$ProcessInfo.f33984c;
            } catch (IOException e16) {
                j.d("Matrix.battery.JiffiesMonitorFeature", e16, "parseProcJiffies fail", new Object[0]);
                jiffiesMonitorFeature$JiffiesSnapshot.f436355c = false;
                z16 = false;
            }
        }
        List listEmptyList = Collections.emptyList();
        if (jiffiesMonitorFeature$ProcessInfo.f33985d.size() > 0) {
            int size = jiffiesMonitorFeature$ProcessInfo.f33985d.size();
            ArrayList arrayList = new ArrayList(jiffiesMonitorFeature$ProcessInfo.f33985d.size());
            Iterator it = jiffiesMonitorFeature$ProcessInfo.f33985d.iterator();
            while (it.hasNext()) {
                ThreadJiffiesSnapshot threadJiffiesSnapshotC = ThreadJiffiesSnapshot.c((JiffiesMonitorFeature$ProcessInfo.ThreadInfo) it.next());
                if (threadJiffiesSnapshotC != null) {
                    arrayList.add(threadJiffiesSnapshotC);
                    if (!z16) {
                        jLongValue += ((Long) threadJiffiesSnapshotC.f436542a).longValue();
                    }
                } else {
                    jiffiesMonitorFeature$JiffiesSnapshot.f436355c = false;
                }
            }
            i16 = size;
            listEmptyList = arrayList;
        }
        jiffiesMonitorFeature$JiffiesSnapshot.f33974g = x2.b(Long.valueOf(jLongValue));
        y2 y2Var = new y2();
        y2Var.f436550a = listEmptyList;
        jiffiesMonitorFeature$JiffiesSnapshot.f33975h = y2Var;
        jiffiesMonitorFeature$JiffiesSnapshot.f33976i = x2.b(Integer.valueOf(i16));
        return jiffiesMonitorFeature$JiffiesSnapshot;
    }

    @Override // yg.d3
    public o2 a(d3 d3Var) {
        return new AnonymousClass1(this, (JiffiesMonitorFeature$JiffiesSnapshot) d3Var, this);
    }

    public o2 c(JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot) {
        return new AnonymousClass1(this, jiffiesMonitorFeature$JiffiesSnapshot, this);
    }

    private JiffiesMonitorFeature$JiffiesSnapshot() {
        this.f33972e = false;
        this.f33977j = y2.b();
    }
}
