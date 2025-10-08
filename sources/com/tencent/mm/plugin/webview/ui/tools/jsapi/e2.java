package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import wq4.bs3;
import wq4.fr3;

/* loaded from: classes8.dex */
public class e2 implements c40.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174961a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b8 f174962b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f174963c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f174964d;

    public e2(y0 y0Var, gj4.y2 y2Var, b8 b8Var, int i16) {
        this.f174964d = y0Var;
        this.f174961a = y2Var;
        this.f174962b = b8Var;
        this.f174963c = i16;
    }

    @Override // c40.h
    public void a(int i16, int i17, String str, c40.i iVar) {
        gj4.y2 y2Var = this.f174961a;
        y0 y0Var = this.f174964d;
        b8 b8Var = this.f174962b;
        if (i16 != 0 || i17 != 0) {
            y0Var.j5(y2Var, "authorize:fail", null);
            ((y1) b8Var).a();
            return;
        }
        if (iVar instanceof c40.i) {
            if (this.f174963c == 2) {
                ((y1) b8Var).a();
                return;
            }
            fr3 fr3Var = ((bs3) ((kf0.b) iVar).f288993d.f66621b.f66604a).f395897d;
            int i18 = fr3Var.f399330d;
            String str2 = fr3Var.f399331e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "NetSceneJSAuthorizeConfirm jsErrcode %d", Integer.valueOf(i18));
            if (i18 == 0) {
                y0Var.j5(y2Var, "authorize:ok", null);
                ((y1) b8Var).a();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "onSceneEnd NetSceneJSAuthorizeConfirm ERROR %s", str2);
                y0Var.j5(y2Var, "authorize:fail", null);
                ((y1) b8Var).a();
            }
        }
    }
}
