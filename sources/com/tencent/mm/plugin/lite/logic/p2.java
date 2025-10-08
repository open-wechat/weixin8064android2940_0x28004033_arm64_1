package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes12.dex */
public abstract class p2 {
    public static String a() {
        return z2.f184813c + "/pkg/wxalitebaselibrary/bundle";
    }

    public static String b(String str, String str2, String str3) {
        if (x8.K0(str2)) {
            str2 = !x8.K0(str3) ? str3 : "_";
        }
        return z2.f184813c + "/pkg/wxalitebaselibrary/" + str2 + "/" + str;
    }

    public static String c(String str, String str2, String str3) {
        if (x8.K0(str2)) {
            str2 = !x8.K0(str3) ? str3 : "_";
        }
        String str4 = z2.f184813c + "/config/" + str + "/" + str2;
        if (!w6.k(str4)) {
            w6.v(str4);
        }
        return str4 + "/config.json";
    }

    public static String d(String str, String str2, String str3) {
        if (x8.K0(str2)) {
            str2 = !x8.K0(str3) ? str3 : "_";
        }
        return z2.f184813c + "/pkg/" + str + "/" + str2;
    }

    public static String e(String str, String str2, String str3) {
        if (x8.K0(str2)) {
            str2 = !x8.K0(str3) ? str3 : "_";
        }
        return z2.f184813c + "/tmp/" + str + "/" + str2 + "/";
    }

    public static String f() {
        String str = z2.f184813c + "/tmp/";
        if (!w6.k(str)) {
            w6.v(str);
        }
        return str;
    }
}
