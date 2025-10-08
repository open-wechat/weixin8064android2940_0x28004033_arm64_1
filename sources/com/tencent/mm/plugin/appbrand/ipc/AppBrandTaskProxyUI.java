package com.tencent.mm.plugin.appbrand.ipc;

import android.webkit.ValueCallback;

/* loaded from: classes13.dex */
public class AppBrandTaskProxyUI extends AppBrandProcessProxyUI {

    /* renamed from: r, reason: collision with root package name */
    public fa1.a f73956r;

    /* renamed from: x, reason: collision with root package name */
    public boolean f73962x;

    /* renamed from: s, reason: collision with root package name */
    public String f73957s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f73958t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f73959u = "";

    /* renamed from: v, reason: collision with root package name */
    public String f73960v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f73961w = "";

    /* renamed from: y, reason: collision with root package name */
    public boolean f73963y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f73964z = false;
    public ValueCallback A = null;
    public ValueCallback B = null;
    public final ValueCallback C = new a0(this);
    public final i0 D = new c0(this);

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fa1.a aVar = this.f73956r;
        if (aVar != null) {
            aVar.getClass();
            oc0.r rVar = (oc0.r) bv4.n0.c(oc0.r.class);
            String str = this.f73960v;
            String str2 = this.f73958t;
            ((nc0.u) rVar).getClass();
            com.tencent.mm.xwebutil.i.a(this, str, str2);
        }
        MMToClientEvent.B(this.f73957s, this.D);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        fa1.a aVar = this.f73956r;
        if (aVar != null) {
            aVar.A();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        fa1.a aVar = this.f73956r;
        if (aVar != null) {
            aVar.z();
        }
    }
}
