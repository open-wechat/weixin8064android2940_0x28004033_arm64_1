package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.opensdk.modelmsg.SendAuth;

/* loaded from: classes6.dex */
public class h3 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e3 f172872a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f172873b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SendAuth.Options f172874c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f172875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172877f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f172878g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f3 f172879h;

    public h3(f3 f3Var, e3 e3Var, String str, SendAuth.Options options, int i16, String str2, String str3, int i17) {
        this.f172879h = f3Var;
        this.f172872a = e3Var;
        this.f172873b = str;
        this.f172874c = options;
        this.f172875d = i16;
        this.f172876e = str2;
        this.f172877f = str3;
        this.f172878g = i17;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f172879h.e(this.f172872a, this.f172873b, this.f172874c);
        com.tencent.mm.pluginsdk.model.app.k1.a(this.f172875d, this.f172876e, this.f172877f, 1, com.tencent.mm.pluginsdk.model.app.w4.a(this.f172878g), 3);
    }
}
