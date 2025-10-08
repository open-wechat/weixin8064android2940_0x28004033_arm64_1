package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes9.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ds.h0 f178744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f178745e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f178746f;

    public n(ds.h0 h0Var, String str, String str2) {
        this.f178744d = h0Var;
        this.f178745e = str;
        this.f178746f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("key_open_sdk_pkg");
        ds.h0 h0Var = this.f178744d;
        if (r4VarM == null) {
            h0Var.a(null);
            return;
        }
        String str = this.f178746f;
        String str2 = this.f178745e;
        r4VarM.A(str2, str);
        h0Var.a(w.j(str2, true));
    }
}
