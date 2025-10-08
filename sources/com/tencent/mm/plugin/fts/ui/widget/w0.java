package com.tencent.mm.plugin.fts.ui.widget;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import mh4.u1;
import rg0.j1;
import wq4.de5;

/* loaded from: classes9.dex */
public abstract class w0 implements com.tencent.mm.modelbase.u0 {
    public static void a(String str, ts2.k kVar, int i16, String str2, String str3, String str4, String str5, int i17) {
        try {
            if (x8.N0(str, String.valueOf(kVar.A), str5)) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer("pardussearch=expose&searchid=");
            stringBuffer.append(kVar.F);
            stringBuffer.append("&query=");
            stringBuffer.append(eo.r0.b(str, "utf8"));
            stringBuffer.append("&type=");
            stringBuffer.append(i16);
            stringBuffer.append("&docid=");
            stringBuffer.append(str2);
            stringBuffer.append("&title=");
            stringBuffer.append(eo.r0.b(str3, "utf8"));
            stringBuffer.append("&clienttimestamp=");
            stringBuffer.append(System.currentTimeMillis());
            stringBuffer.append("&sug=");
            stringBuffer.append(eo.r0.b(str4, "utf8"));
            stringBuffer.append("&relatedsug=");
            stringBuffer.append(eo.r0.b(str5, "utf8"));
            stringBuffer.append("&sugtype=");
            stringBuffer.append(i17);
            stringBuffer.append("&requestid=");
            stringBuffer.append(kVar.A);
            stringBuffer.append("&sessionid=");
            stringBuffer.append(es2.p.f223687c);
            stringBuffer.append("&extinfo=");
            stringBuffer.append(kVar.K);
            m2.j("MicroMsg.FTS.PardusSearchLogic", "realtimeSearchExposeReport %s", stringBuffer.toString());
            de5 de5Var = new de5();
            de5Var.f397325t = stringBuffer.toString();
            j1.d().g(new u1(de5Var));
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.PardusSearchLogic", e16, "realtimeSearchExposeReport", new Object[0]);
        }
    }
}
