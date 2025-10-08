package com.tencent.mapsdk.internal;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap<String, String> f32028a = new HashMap<>();

    private o() {
    }

    public static <T extends p> void a(Class<T> cls) throws IllegalAccessException, InstantiationException {
        try {
            T tNewInstance = cls.newInstance();
            if (tNewInstance != null) {
                String strClassName = tNewInstance.className();
                if ("".equals(strClassName)) {
                    strClassName = cls.getName();
                }
                f32028a.put(strClassName, cls.getName());
            }
        } catch (IllegalAccessException | InstantiationException unused) {
        }
    }

    public static String a(String str) {
        return f32028a.get(str);
    }
}
