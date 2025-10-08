package com.tencent.xweb;

import android.content.Context;
import gg5.w3;
import gg5.x3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class a3 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f204196a;

    /* renamed from: b, reason: collision with root package name */
    public static long f204197b;

    /* renamed from: c, reason: collision with root package name */
    public static eg5.c f204198c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f204199d;

    public static synchronized void a(Context context, h2 h2Var) {
        w3.f("XWebSdkInternal", String.format("initXWebEnvironment, logInterface:%s, reportInterface:%s, spProvider:%s, libraryLoader:%s, webViewExtensionListener:%s, sevenZipDecompressor:%s", h2Var.f204278a, h2Var.f204279b, h2Var.f204280c, h2Var.f204281d, h2Var.f204282e, h2Var.f204283f));
        gg5.x xVar = h2Var.f204278a;
        if (xVar != null) {
            w3.f247087a = xVar;
        }
        n1 n1Var = h2Var.f204279b;
        if (n1Var != null) {
            gg5.t0.f247072c = n1Var;
        }
        v vVar = h2Var.f204280c;
        if (vVar != null) {
            synchronized (x3.class) {
                if (vVar != null) {
                    x3.f247090a = vVar;
                }
            }
        }
        a0 a0Var = h2Var.f204281d;
        if (a0Var != null) {
            b0.f204203a = a0Var;
        }
        gg5.u0 u0Var = h2Var.f204282e;
        if (u0Var != null) {
            XWalkEnvironment.f321781o = u0Var;
        }
        x xVar2 = h2Var.f204283f;
        if (xVar2 != null) {
            ig5.c.f270012a = xVar2;
        }
        XWalkEnvironment.q(context);
        u0 u0Var2 = t0.f204586a;
    }

    public static boolean b(zf5.a aVar, ArrayList arrayList) throws NoSuchMethodException, SecurityException {
        int iOrdinal = aVar.ordinal();
        int i16 = 0;
        if (iOrdinal == 0) {
            if (arrayList == null || arrayList.isEmpty()) {
                w3.f("XWebUpdateHttpDnsHostList", "addHttpDnsHostList fail, add empty list");
                return false;
            }
            String strB = p2.b("http-dns");
            w3.f("XWebUpdateHttpDnsHostList", "addHttpDnsHostList, current: " + strB);
            ArrayList arrayList2 = new ArrayList();
            if (strB == null || strB.length() == 0) {
                w3.f("XWebUpdateHttpDnsHostList", "addHttpDnsHostList, current is empty, add success");
            } else {
                arrayList2.addAll(Arrays.asList(strB.split("\\|")));
                while (i16 < arrayList.size()) {
                    if (arrayList2.contains(arrayList.get(i16))) {
                        w3.f("XWebUpdateHttpDnsHostList", "addHttpDnsHostList, add " + ((String) arrayList.get(i16)) + " fail, exist");
                    } else {
                        arrayList2.add((String) arrayList.get(i16));
                        w3.f("XWebUpdateHttpDnsHostList", "addHttpDnsHostList, add " + ((String) arrayList.get(i16)) + " success");
                    }
                    i16++;
                }
                arrayList = arrayList2;
            }
            StringBuilder sb6 = new StringBuilder();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb6.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    }
                    sb6.append((CharSequence) "|");
                }
            }
            String string = sb6.toString();
            p2.c("http-dns", string);
            w3.f("XWebUpdateHttpDnsHostList", "after addHttpDnsHostList, list: " + string);
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                w3.f("XWebSdkInternal", "updateHttpDnsHostListInternal fail, unsupported UpdateHttpDns type");
                return false;
            }
            String strB2 = p2.b("http-dns");
            if (strB2 != null && strB2.length() != 0) {
                p2.c("http-dns", "");
            }
            String strB3 = p2.b("http-dns");
            if (strB3 == null || strB3.length() == 0) {
                w3.f("XWebUpdateHttpDnsHostList", "deleteAllHttpDnsHostList success");
                return true;
            }
            w3.f("XWebUpdateHttpDnsHostList", "deleteAllHttpDnsHostList fail");
            return false;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            w3.f("XWebUpdateHttpDnsHostList", "deleteHttpDnsHostList fail, delete empty list");
            return false;
        }
        String strB4 = p2.b("http-dns");
        w3.f("XWebUpdateHttpDnsHostList", "deleteHttpDnsHostList, current: " + strB4);
        ArrayList arrayList3 = new ArrayList();
        if (strB4 == null || strB4.length() == 0) {
            w3.f("XWebUpdateHttpDnsHostList", "deleteHttpDnsHostList, current is empty, delete fail");
            return false;
        }
        arrayList3.addAll(Arrays.asList(strB4.split("\\|")));
        while (i16 < arrayList.size()) {
            if (arrayList3.contains(arrayList.get(i16))) {
                arrayList3.remove(arrayList.get(i16));
                w3.f("XWebUpdateHttpDnsHostList", "deleteHttpDnsHostList, delete " + ((String) arrayList.get(i16)) + " success");
            } else {
                w3.f("XWebUpdateHttpDnsHostList", "deleteHttpDnsHostList, delete " + ((String) arrayList.get(i16)) + " fail, not exist");
            }
            i16++;
        }
        StringBuilder sb7 = new StringBuilder();
        Iterator it5 = arrayList3.iterator();
        if (it5.hasNext()) {
            while (true) {
                sb7.append((CharSequence) it5.next());
                if (!it5.hasNext()) {
                    break;
                }
                sb7.append((CharSequence) "|");
            }
        }
        String string2 = sb7.toString();
        p2.c("http-dns", string2);
        w3.f("XWebUpdateHttpDnsHostList", "after deleteHttpDnsHostList, list: " + string2);
        return true;
    }
}
