package com.tencent.mm.plugin.performance.watchdogs;

import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import rg.q3;

/* loaded from: classes11.dex */
public abstract class a1 {
    public static Collection a() {
        HashMap map = new HashMap();
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        if (threadGroup == null) {
            m2.e("MicroMsg.ThreadInfoReader", "getJavaThreads failed", null);
            return map.values();
        }
        Thread[] threadArr = new Thread[threadGroup.activeCount() * 2];
        int iEnumerate = threadGroup.enumerate(threadArr);
        for (int i16 = 0; i16 < iEnumerate; i16++) {
            Thread thread = threadArr[i16];
            String name = thread.getName();
            if (!x8.K0(name)) {
                String strReplaceAll = name.replaceAll("[0-9]\\d*", "?");
                if (strReplaceAll.contains("Binder:")) {
                    strReplaceAll = "Binder:?_?";
                }
                z0 z0Var = new z0();
                z0Var.f144363a = strReplaceAll;
                z0Var.f144364b = thread.getId();
                y0 y0Var = (y0) map.get(strReplaceAll);
                if (y0Var == null) {
                    y0Var = new y0(strReplaceAll);
                    map.put(strReplaceAll, y0Var);
                }
                ((LinkedList) y0Var.f144347b).add(z0Var);
            }
        }
        LinkedList linkedList = new LinkedList(map.values());
        Collections.sort(linkedList, new w0());
        return linkedList;
    }

    public static int b() {
        try {
            String[] strArrSplit = d("/proc/self/status", '\n').trim().split("\n");
            Pattern patternCompile = Pattern.compile("\\d+");
            for (String str : strArrSplit) {
                if (str.startsWith("Threads")) {
                    Matcher matcher = patternCompile.matcher(str);
                    if (matcher.find()) {
                        return x8.D1(matcher.group(), 0);
                    }
                }
            }
            m2.s("MicroMsg.ThreadInfoReader", "[getProcessThreadCount] Wrong!", strArrSplit[24]);
            return x8.D1(strArrSplit[24].trim(), 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static List c() {
        File[] fileArrListFiles;
        String str;
        HashMap map = new HashMap();
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        char c16 = 1;
        String str2 = "MicroMsg.ThreadInfoReader";
        if (threadGroup == null) {
            m2.e("MicroMsg.ThreadInfoReader", "getJavaThreads failed", null);
        } else {
            Thread[] threadArr = new Thread[threadGroup.activeCount() * 2];
            int iEnumerate = threadGroup.enumerate(threadArr);
            for (int i16 = 0; i16 < iEnumerate; i16++) {
                Thread thread = threadArr[i16];
                if (thread instanceof HandlerThread) {
                    z0 z0Var = new z0();
                    z0Var.f144363a = thread.getName();
                    long threadId = ((HandlerThread) thread).getThreadId();
                    z0Var.f144364b = threadId;
                    map.put(Long.valueOf(threadId), z0Var);
                    z0Var.f144365c = true;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        File file = new File("/proc/self/task/");
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            Pattern patternCompile = Pattern.compile(" ");
            int length = fileArrListFiles.length;
            int i17 = 0;
            while (i17 < length) {
                try {
                    String[] strArrSplit = patternCompile.split(d("/proc/self/task/" + fileArrListFiles[i17].getName() + "/stat", ' '));
                    z0 z0Var2 = new z0();
                    z0Var2.f144364b = Long.parseLong(strArrSplit[0]);
                    z0Var2.f144363a = strArrSplit[c16].replace("(", "").replace(")", "");
                    z0Var2.f144366d = strArrSplit[2].replace("'", "");
                    arrayList.add(z0Var2);
                    str = str2;
                    try {
                        String polishName = q3.f345378a.b(z0Var2.f144363a, (int) z0Var2.f144364b);
                        if (TextUtils.isEmpty(polishName)) {
                            polishName = z0Var2.f144363a;
                        }
                        kotlin.jvm.internal.o.g(polishName, "polishName");
                        z0 z0Var3 = (z0) map.get(Long.valueOf(z0Var2.f144364b));
                        if (z0Var3 != null) {
                            z0Var2.f144363a = polishName.concat("J");
                            z0Var2.f144365c = z0Var3.f144365c;
                        } else {
                            z0Var2.f144363a = polishName;
                        }
                        str2 = str;
                    } catch (Exception e16) {
                        e = e16;
                        str2 = str;
                        vi.j.b(str2, vi.m.e(e), new Object[0]);
                        i17++;
                        c16 = 1;
                    }
                } catch (Exception e17) {
                    e = e17;
                    str = str2;
                }
                i17++;
                c16 = 1;
            }
        }
        HashMap map2 = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            z0 z0Var4 = (z0) it.next();
            String name = z0Var4.f144363a;
            kotlin.jvm.internal.o.g(name, "name");
            String strH = wi.e.h(name, -1, false);
            y0 y0Var = (y0) map2.get(strH);
            if (y0Var == null) {
                y0Var = new y0(strH);
                map2.put(strH, y0Var);
            }
            ((LinkedList) y0Var.f144347b).add(z0Var4);
        }
        LinkedList linkedList = new LinkedList(map2.values());
        Collections.sort(linkedList, new x0());
        return linkedList;
    }

    public static String d(String str, char c16) throws IOException {
        BufferedReader bufferedReader;
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            StringBuilder sb6 = new StringBuilder();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            String string = sb6.toString();
                            fileInputStream.close();
                            return string;
                        }
                        sb6.append(line);
                        sb6.append(c16);
                    } catch (Throwable th6) {
                        th = th6;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
            }
        } catch (Throwable th8) {
            try {
                fileInputStream.close();
            } catch (Throwable th9) {
                th8.addSuppressed(th9);
            }
            throw th8;
        }
    }
}
