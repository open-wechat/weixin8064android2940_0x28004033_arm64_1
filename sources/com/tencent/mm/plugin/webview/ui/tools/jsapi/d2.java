package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;
import wq4.fr3;
import wq4.hs3;

/* loaded from: classes8.dex */
public class d2 implements c40.j {

    /* renamed from: a */
    public final /* synthetic */ gj4.y2 f174933a;

    /* renamed from: b */
    public final /* synthetic */ b8 f174934b;

    /* renamed from: c */
    public final /* synthetic */ String f174935c;

    /* renamed from: d */
    public final /* synthetic */ y0 f174936d;

    public d2(y0 y0Var, gj4.y2 y2Var, b8 b8Var, String str) {
        this.f174936d = y0Var;
        this.f174933a = y2Var;
        this.f174934b = b8Var;
        this.f174935c = str;
    }

    @Override // c40.j
    public void a(int i16, int i17, String str, c40.k kVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        b8 b8Var = this.f174934b;
        gj4.y2 y2Var = this.f174933a;
        y0 y0Var = this.f174936d;
        if (i16 != 0 || i17 != 0) {
            y0Var.j5(y2Var, "login:fail", null);
            ((y1) b8Var).a();
            return;
        }
        if (kVar instanceof c40.k) {
            hs3 hs3VarK = ((kf0.c) kVar).K();
            fr3 fr3Var = hs3VarK.f400994d;
            int i18 = fr3Var.f399330d;
            String str2 = fr3Var.f399331e;
            String str3 = hs3VarK.f401003p;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "NetSceneJSLogin jsErrcode %d", Integer.valueOf(i18));
            if (i18 == -12000) {
                com.tencent.mm.sdk.platformtools.x3.h(new c2(this, hs3VarK, str3));
                return;
            }
            if (i18 != 0) {
                y0Var.j5(y2Var, "login:fail", null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "onSceneEnd NetSceneJSLogin %s", str2);
                ((y1) b8Var).a();
            } else {
                String str4 = hs3VarK.f400995e;
                HashMap map = new HashMap();
                map.put("code", str4);
                y0Var.j5(y2Var, "login:ok", map);
                ((y1) b8Var).a();
            }
        }
    }
}
