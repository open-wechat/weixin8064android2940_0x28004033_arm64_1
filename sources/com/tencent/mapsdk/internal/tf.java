package com.tencent.mapsdk.internal;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class tf {

    /* renamed from: a */
    public static final String f33000a = "txmapengine";

    /* renamed from: b */
    public static String f33001b = "release";

    /* renamed from: c */
    public static String f33002c = "undefined";

    /* renamed from: d */
    public static boolean f33003d = false;

    /* renamed from: e */
    public static boolean f33004e = false;

    /* renamed from: f */
    public static boolean f33005f = false;

    /* renamed from: g */
    public static boolean f33006g = false;

    /* renamed from: h */
    public static boolean f33007h = false;

    /* renamed from: i */
    public static int f33008i = 0;

    /* renamed from: j */
    public static String f33009j = "";

    /* renamed from: k */
    public static String f33010k = "";

    /* renamed from: l */
    public static String f33011l = "";

    /* renamed from: m */
    public static String f33012m = "";

    /* renamed from: n */
    public static String f33013n = "tms";

    /* renamed from: o */
    public static String f33014o = "undefined";

    /* renamed from: p */
    public static List<b> f33015p = new ArrayList(10);

    public interface a {
        void a(Context context, String str);

        void i();
    }

    public enum b {
        PLUGIN("shell.adapter.LocPluginModular"),
        BUGLY("bugly.TMSBugly"),
        BEACON("beacon.TMSBeaconReport");


        /* renamed from: d */
        public String f33020d;

        b(String str) {
            this.f33020d = str;
        }
    }

    /* loaded from: classes10.dex */
    public interface c {
        byte[] a();
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r8) throws java.io.IOException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 750
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tf.a(android.content.Context):void");
    }

    private static String b() {
        return f33002c + "-" + f33001b;
    }

    private static String a() {
        return f33009j + "-" + f33014o;
    }

    private static String a(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f33002c + "-" + f33001b);
        sb6.append("!");
        sb6.append(str);
        return sb6.toString();
    }
}
