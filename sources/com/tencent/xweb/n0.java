package com.tencent.xweb;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import gg5.w3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static List f204330a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static List f204331b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static List f204332c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static boolean f204333d;

    static {
        b();
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (!strTrim.startsWith("http")) {
            strTrim = "http://".concat(strTrim);
        }
        String host = Uri.parse(strTrim).getHost();
        w3.f("UrlDispatcher", "getHost, host:" + host + ", url:" + strTrim);
        return host;
    }

    public static synchronized boolean b() {
        if (f204333d) {
            return true;
        }
        try {
            String strG = b.m().g("tools_white_list_host_suffix", "tools");
            String strG2 = b.m().g("new_white_list_host_suffix", "tools");
            String strG3 = b.m().g("new_black_list_host_suffix", "tools");
            f204330a.addAll(d(strG));
            f204331b.addAll(d(strG2));
            f204332c.addAll(d(strG3));
            f204333d = true;
        } catch (Throwable th6) {
            w3.d("UrlDispatcher", "init failed error", th6);
        }
        return f204333d;
    }

    public static boolean c(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                if (FlattProperty.PROC_ALL.equalsIgnoreCase(str2)) {
                    return true;
                }
                if (str.endsWith(str2) && (str.length() == str2.length() || str.charAt((str.length() - str2.length()) - 1) == '.')) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List d(String str) {
        String[] strArrSplit;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length != 0) {
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2.trim());
                }
            }
        }
        return arrayList;
    }
}
