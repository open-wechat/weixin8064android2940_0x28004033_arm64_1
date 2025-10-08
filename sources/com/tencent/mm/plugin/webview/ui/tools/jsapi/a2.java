package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;
import wq4.fr3;
import wq4.fs3;

/* loaded from: classes8.dex */
public class a2 implements c40.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174849a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b8 f174850b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f174851c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f174852d;

    public a2(y0 y0Var, gj4.y2 y2Var, b8 b8Var, int i16) {
        this.f174852d = y0Var;
        this.f174849a = y2Var;
        this.f174850b = b8Var;
        this.f174851c = i16;
    }

    @Override // c40.l
    public void a(int i16, int i17, String str, c40.m mVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        gj4.y2 y2Var = this.f174849a;
        y0 y0Var = this.f174852d;
        b8 b8Var = this.f174850b;
        if (i16 != 0 || i17 != 0) {
            y0Var.j5(y2Var, "login:fail", null);
            ((y1) b8Var).a();
            return;
        }
        if (mVar instanceof c40.m) {
            if (this.f174851c == 2) {
                ((y1) b8Var).a();
                return;
            }
            fs3 fs3VarK = ((kf0.d) mVar).K();
            fr3 fr3Var = fs3VarK.f399346d;
            int i18 = fr3Var.f399330d;
            String str2 = fr3Var.f399331e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "stev NetSceneJSLoginConfirm jsErrcode %d", Integer.valueOf(i18));
            if (i18 != 0) {
                y0Var.j5(y2Var, "login:fail", null);
                ((y1) b8Var).a();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "onSceneEnd NetSceneJSLoginConfirm %s", str2);
            } else {
                String str3 = fs3VarK.f399347e;
                HashMap map = new HashMap();
                map.put("code", str3);
                y0Var.j5(y2Var, "login:ok", map);
                ((y1) b8Var).a();
            }
        }
    }
}
