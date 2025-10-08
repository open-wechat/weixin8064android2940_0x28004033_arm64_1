package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public abstract class y {
    public static String a(String str, String str2) {
        if (str == null) {
            return null;
        }
        return str.equals(str2) ? str : String.format("%s(%s)", str, str2);
    }
}
