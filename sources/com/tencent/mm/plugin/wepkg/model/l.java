package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class l {
    public static String a(String str) {
        if (x8.K0(str)) {
            return "";
        }
        return c() + str + "/";
    }

    public static String b(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return "";
        }
        return a(str) + str2;
    }

    public static String c() {
        return com.tencent.mm.plugin.game.commlib.util.m.d() + "wepkg/";
    }
}
