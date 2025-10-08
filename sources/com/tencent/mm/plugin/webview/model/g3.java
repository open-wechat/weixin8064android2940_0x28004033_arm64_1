package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.opensdk.modelmsg.SendAuth;

/* loaded from: classes6.dex */
public class g3 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SendAuth.Options f172855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f172856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f172857c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f172858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f172859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172860f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f3 f172861g;

    public g3(f3 f3Var, SendAuth.Options options, String str, int i16, boolean z16, int i17, String str2) {
        this.f172861g = f3Var;
        this.f172855a = options;
        this.f172856b = str;
        this.f172857c = i16;
        this.f172858d = z16;
        this.f172859e = i17;
        this.f172860f = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f172861g.d(-2, this.f172855a, this.f172856b, this.f172857c, this.f172858d);
        com.tencent.mm.pluginsdk.model.app.k1.a(this.f172859e, this.f172860f, this.f172856b, 1, com.tencent.mm.pluginsdk.model.app.w4.a(this.f172857c), 4);
    }
}
