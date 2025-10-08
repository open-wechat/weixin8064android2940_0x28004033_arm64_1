package com.tencent.mm.plugin.expt.hellhound.ext.session.config;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.ks4;

/* loaded from: classes14.dex */
public abstract class g {
    public static void a(String str) {
        ks4 ks4VarE;
        h65.b bVarM;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b bVar = c.f94238a;
        if (str == null || (ks4VarE = cy1.c.e()) == null || (bVarM = bVar.m(ks4VarE.f403407d)) == null) {
            return;
        }
        String str2 = ks4VarE.f403407d;
        if (str2 == null ? false : o.b("145", bVar.a(str2))) {
            return;
        }
        m2.j("HABBYGE-MALI.HellKSessionConfig", "HellK, updateCurSid, old: " + ks4VarE.f403407d, null);
        String str3 = str + '_' + bVarM.a(1);
        ks4VarE.f403407d = str3;
        cy1.c.l(ks4VarE);
        if (bVar.j()) {
            Object objA = bVarM.a(0);
            o.f(objA, "get(...)");
            c.f94240c = (String) objA;
        }
        m2.j("HABBYGE-MALI.HellKSessionConfig", "HellK, updateCurSid, new: " + str3, null);
    }
}
