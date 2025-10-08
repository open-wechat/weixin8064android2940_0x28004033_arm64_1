package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes.dex */
public class i8 implements com.tencent.mm.plugin.appbrand.s9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oc0.t f84556a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandUI f84557b;

    public i8(AppBrandUI appBrandUI, oc0.t tVar) {
        this.f84557b = appBrandUI;
        this.f84556a = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void b() {
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void d() {
        final oc0.t tVar = this.f84556a;
        this.f84557b.runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.i8$$a
            @Override // java.lang.Runnable
            public final void run() {
                ((nc0.y) tVar).aa(com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
        });
    }
}
