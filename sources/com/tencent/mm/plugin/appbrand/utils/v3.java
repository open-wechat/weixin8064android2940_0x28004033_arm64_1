package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public abstract class v3 {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\u2028", "\\n").replace("\u2029", "\\n");
    }
}
