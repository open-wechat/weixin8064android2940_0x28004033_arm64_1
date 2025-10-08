package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import wq4.ds3;
import wq4.fr3;

/* loaded from: classes8.dex */
public class h2 implements c40.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175042a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b8 f175043b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f175044c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175045d;

    public h2(y0 y0Var, gj4.y2 y2Var, b8 b8Var, String str) {
        this.f175045d = y0Var;
        this.f175042a = y2Var;
        this.f175043b = b8Var;
        this.f175044c = str;
    }

    @Override // c40.f
    public void a(int i16, int i17, String str, c40.g gVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        b8 b8Var = this.f175043b;
        gj4.y2 y2Var = this.f175042a;
        y0 y0Var = this.f175045d;
        if (i16 != 0 || i17 != 0) {
            y0Var.j5(y2Var, "authorize:fail", null);
            ((y1) b8Var).a();
            return;
        }
        if (gVar instanceof c40.g) {
            ds3 ds3Var = (ds3) ((kf0.a) gVar).f288990d.f66621b.f66604a;
            fr3 fr3Var = ds3Var.f397597d;
            int i18 = fr3Var.f399330d;
            String str2 = fr3Var.f399331e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "NetSceneJSAuthorize jsErrcode %d", Integer.valueOf(i18));
            if (i18 == -12000) {
                com.tencent.mm.sdk.platformtools.x3.h(new g2(this, ds3Var));
                return;
            }
            if (i18 == 0) {
                y0Var.j5(y2Var, "authorize:ok", null);
                ((y1) b8Var).a();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "onSceneEnd NetSceneJSAuthorize ERROR %s", str2);
                y0Var.j5(y2Var, "authorize:fail", null);
                ((y1) b8Var).a();
            }
        }
    }
}
