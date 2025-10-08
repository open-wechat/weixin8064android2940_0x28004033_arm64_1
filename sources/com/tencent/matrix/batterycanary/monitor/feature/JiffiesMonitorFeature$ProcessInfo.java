package com.tencent.matrix.batterycanary.monitor.feature;

import android.os.SystemClock;
import android.text.TextUtils;
import dh.m;
import dh.t1;
import dh.u1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pg.d;
import vi.j;

/* loaded from: classes11.dex */
public class JiffiesMonitorFeature$ProcessInfo {

    /* renamed from: a */
    public int f33982a;

    /* renamed from: b */
    public String f33983b;

    /* renamed from: c */
    public long f33984c;

    /* renamed from: d */
    public List f33985d = Collections.emptyList();

    public static class ThreadInfo {

        /* renamed from: a */
        public int f33986a;

        /* renamed from: b */
        public int f33987b;

        /* renamed from: c */
        public String f33988c;

        /* renamed from: d */
        public String f33989d;

        /* renamed from: e */
        public long f33990e;

        public void a() throws IOException {
            t1 t1VarE = u1.e(this.f33986a, this.f33987b);
            if (t1VarE != null && !TextUtils.isEmpty(t1VarE.f211446a)) {
                this.f33988c = t1VarE.f211446a;
                this.f33989d = t1VarE.f211447b;
                this.f33990e = t1VarE.a();
                return;
            }
            throw new IOException("parse fail: " + m.a("/proc/" + this.f33986a + "/task/" + this.f33987b + "/stat"));
        }

        public String toString() {
            return "thread:" + this.f33988c + "(" + this.f33987b + ") " + this.f33990e;
        }
    }

    public static JiffiesMonitorFeature$ProcessInfo a(int i16, boolean z16) throws NumberFormatException {
        List listEmptyList;
        File[] fileArrListFiles;
        JiffiesMonitorFeature$ProcessInfo jiffiesMonitorFeature$ProcessInfo = new JiffiesMonitorFeature$ProcessInfo();
        jiffiesMonitorFeature$ProcessInfo.f33982a = i16;
        jiffiesMonitorFeature$ProcessInfo.f33983b = d.c() ? vi.m.b(d.d().f326958b) : "default";
        if (z16) {
            int i17 = jiffiesMonitorFeature$ProcessInfo.f33982a;
            File file = new File("/proc/" + i17 + "/task/");
            try {
                if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                    listEmptyList = Collections.emptyList();
                } else {
                    ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            try {
                                int i18 = Integer.parseInt(file2.getName());
                                ThreadInfo threadInfo = new ThreadInfo();
                                threadInfo.f33986a = i17;
                                threadInfo.f33987b = i18;
                                arrayList.add(threadInfo);
                            } catch (Exception e16) {
                                j.d("Matrix.battery.JiffiesMonitorFeature", e16, "parse thread error: " + file2.getName(), new Object[0]);
                            }
                        }
                    }
                    listEmptyList = arrayList;
                }
            } catch (Exception e17) {
                j.d("Matrix.battery.JiffiesMonitorFeature", e17, "list thread dir error", new Object[0]);
                listEmptyList = Collections.emptyList();
                jiffiesMonitorFeature$ProcessInfo.f33985d = listEmptyList;
                SystemClock.uptimeMillis();
                System.currentTimeMillis();
                return jiffiesMonitorFeature$ProcessInfo;
            }
            jiffiesMonitorFeature$ProcessInfo.f33985d = listEmptyList;
        }
        SystemClock.uptimeMillis();
        System.currentTimeMillis();
        return jiffiesMonitorFeature$ProcessInfo;
    }

    public void b() throws IOException {
        t1 t1VarD = u1.d(this.f33982a);
        if (t1VarD != null) {
            this.f33983b = t1VarD.f211446a;
            this.f33984c = t1VarD.a();
            return;
        }
        throw new IOException("parse fail: " + m.a("/proc/" + this.f33982a + "/stat"));
    }

    public String toString() {
        return "process:" + this.f33983b + "(" + this.f33982a + ") thread size:" + this.f33985d.size();
    }
}
