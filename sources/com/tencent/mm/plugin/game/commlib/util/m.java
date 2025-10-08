package com.tencent.mm.plugin.game.commlib.util;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final String f131014a = vj0.b.e() + "game/";

    /* renamed from: b, reason: collision with root package name */
    public static final String f131015b = vj0.b.D() + "game/";

    public static boolean a(r6 r6Var, long j16) {
        r6[] r6VarArrE;
        if (r6Var == null || !r6Var.m()) {
            return false;
        }
        if (r6Var.x()) {
            if (System.currentTimeMillis() - r6Var.y() <= j16) {
                return true;
            }
            m2.j("MicroMsg.GameFileManager", "remove file:%s, lifetime:%d", r6Var.o(), Long.valueOf(j16));
            r6Var.l();
            return true;
        }
        if (!r6Var.w() || (r6VarArrE = r6Var.E()) == null) {
            return true;
        }
        for (r6 r6Var2 : r6VarArrE) {
            a(r6Var2, j16);
        }
        return true;
    }

    public static String b(l lVar) {
        return f131015b + lVar.name() + "/";
    }

    public static String c(l lVar) {
        String str;
        StringBuilder sb6 = new StringBuilder();
        String strD = e8.d(a3.f199467a.c(), "account");
        if (x8.K0(strD)) {
            str = f131015b;
        } else {
            str = vj0.b.D() + strD + "/game/";
        }
        m2.j("MicroMsg.GameFileManager", "getGameSdcardRootPathByUin, validPath:%s", str);
        sb6.append(str);
        sb6.append(lVar.name());
        sb6.append("/");
        return sb6.toString();
    }

    public static String d() {
        String str;
        String strD = e8.d(a3.f199467a.c(), "account");
        if (x8.K0(strD)) {
            str = f131014a;
        } else {
            str = vj0.b.e() + strD + "/game/";
        }
        m2.j("MicroMsg.GameFileManager", "getGameDataRootPathByUin, validPath:%s", str);
        return str;
    }

    public static String e(l lVar) {
        return d() + lVar.name() + "/";
    }

    public static void f(String str) {
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.GameFileManager", "delete file:%s, ret:%b", str, Boolean.valueOf(w6.h(str)));
    }
}
