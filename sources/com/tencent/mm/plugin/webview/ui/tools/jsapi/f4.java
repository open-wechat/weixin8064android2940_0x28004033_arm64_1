package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class f4 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174989e;

    public f4(y0 y0Var, gj4.y2 y2Var) {
        this.f174989e = y0Var;
        this.f174988d = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iOrdinal = ((ge4.a) obj).f237818a.ordinal();
        y0 y0Var = this.f174989e;
        gj4.y2 y2Var = this.f174988d;
        if (iOrdinal == 0) {
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
        } else if (iOrdinal == 1) {
            y0Var.j5(y2Var, y2Var.f247564i + ":insufficient", null);
        } else if (iOrdinal == 2) {
            y0Var.j5(y2Var, y2Var.f247564i + ":intercept", null);
        }
        y0Var.getClass();
        return null;
    }
}
