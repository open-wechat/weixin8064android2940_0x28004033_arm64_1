package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes9.dex */
public abstract class w {
    public static boolean a() {
        if (v9.f182561c) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return false;
    }

    public static boolean b(String str) {
        r4 r4VarM;
        if (!a() || str == null || (r4VarM = r4.M("GameCenter.DebugTool")) == null) {
            return false;
        }
        return r4VarM.getBoolean(str, false);
    }

    public static String c(String str) {
        r4 r4VarM;
        return (!a() || str == null || (r4VarM = r4.M("GameCenter.DebugTool")) == null) ? "" : r4VarM.getString(str, "");
    }

    public static boolean d(String str, String str2) {
        if (!a() || str == null) {
            return false;
        }
        if (str2 == null) {
            str2 = "";
        }
        r4 r4VarM = r4.M("GameCenter.DebugTool");
        if (r4VarM == null) {
            return false;
        }
        return r4VarM.A(str, str2);
    }
}
