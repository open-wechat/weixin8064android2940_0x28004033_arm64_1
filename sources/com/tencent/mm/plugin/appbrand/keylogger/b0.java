package com.tencent.mm.plugin.appbrand.keylogger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class b0 {

    /* renamed from: a */
    public static final Map f79260a = new HashMap();

    /* renamed from: b */
    public static final Map f79261b = new HashMap();

    /* renamed from: c */
    public static final Map f79262c = new HashMap();

    public static List a(Class cls, String str) {
        String str2 = cls.getName() + "_" + str;
        Map map = f79261b;
        if (((HashMap) map).containsKey(str2)) {
            return (List) ((HashMap) map).get(str2);
        }
        ArrayList arrayList = new ArrayList();
        y81.m.e(c(cls, str), new a0(arrayList));
        ((HashMap) map).put(str2, arrayList);
        return arrayList;
    }

    public static String b(Class cls) {
        String name = cls.getName();
        Map map = f79260a;
        if (((HashMap) map).containsKey(name)) {
            return (String) ((HashMap) map).get(name);
        }
        try {
            String str = (String) cls.getDeclaredField("NAME").get(null);
            ((HashMap) map).put(name, str);
            return str;
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return null;
        }
    }

    public static y81.m c(Class cls, String str) {
        String str2 = cls.getName() + "\u2014" + str;
        Map map = f79262c;
        if (((HashMap) map).containsKey(str2)) {
            return (y81.m) ((HashMap) map).get(str2);
        }
        try {
            List list = (List) new hn5.b(cls, cls).f("sStepNodes");
            if (list == null) {
                return null;
            }
            y81.m mVarC = y81.m.c(list, str);
            ((HashMap) map).put(str2, mVarC);
            return mVarC;
        } catch (hn5.c unused) {
            return null;
        }
    }
}
