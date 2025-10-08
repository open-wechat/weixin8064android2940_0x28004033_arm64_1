package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class o implements z0 {

    /* renamed from: d */
    public final /* synthetic */ WebViewStubProxyUI f173503d;

    public o(WebViewStubProxyUI webViewStubProxyUI) {
        this.f173503d = webViewStubProxyUI;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void J1() {
        z0 z0Var = this.f173503d.f173416f;
        if (z0Var == null) {
            return;
        }
        z0Var.J1();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void L1(String str) {
        this.f173503d.f173416f.L1(str);
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public int M1() {
        return this.f173503d.f173416f.M1();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void R2(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void Ta() {
        this.f173503d.f173416f.Ta();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public boolean U2(int i16) {
        this.f173503d.f173416f.U2(i16);
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void Wc(int i16, Bundle bundle) {
        this.f173503d.f173416f.Wc(i16, bundle);
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void Y2(String str, String str2) {
        this.f173503d.f173416f.Y2(str, str2);
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String Y5() {
        return this.f173503d.f173416f.Y5();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public boolean Ze(h hVar) {
        this.f173503d.f173416f.Ze(hVar);
        return false;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void b(Bundle bundle) {
        this.f173503d.f173416f.b(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public Bundle b6(String str, String str2) {
        return this.f173503d.f173416f.b6(str, str2);
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) {
        this.f173503d.f173416f.callback(i16, bundle);
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void dd(Bundle bundle) {
        this.f173503d.f173416f.dd(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        return this.f173503d.f173416f.eh();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public Bundle f1(int i16, Bundle bundle) {
        z0 z0Var = this.f173503d.f173416f;
        if (z0Var != null) {
            return z0Var.f1(i16, bundle);
        }
        m2.s("MicroMsg.callbackerWrapper", "invokeAsResult callbacker is null", null);
        return new Bundle();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        return this.f173503d.f173416f.getCurrentUrl();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void ob(String str, String str2) {
        this.f173503d.f173416f.ob(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0028  */
    @Override // com.tencent.mm.plugin.webview.stub.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean rh(java.lang.String r10, java.lang.String r11, android.os.Bundle r12, boolean r13) {
        /*
            r9 = this;
            r0 = 0
            java.lang.String r1 = "MicroMsg.callbackerWrapper"
            java.lang.String r2 = "onHandleEnd in callbackerWrapper"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            com.tencent.mm.plugin.webview.stub.WebViewStubProxyUI r0 = r9.f173503d
            r1 = 1
            r0.f173420m = r1
            r0.getClass()
            r2 = 0
            if (r11 == 0) goto L28
            java.lang.String r3 = ":"
            java.lang.String[] r3 = r11.split(r3)
            int r4 = r3.length
            if (r4 <= 0) goto L28
            r3 = r3[r2]
            java.lang.String r4 = "startMonitoringBeacons"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L28
            goto L29
        L28:
            r1 = r2
        L29:
            r0.f173415e = r1
            com.tencent.mm.plugin.webview.stub.n r1 = new com.tencent.mm.plugin.webview.stub.n
            r3 = r1
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            r0.runOnUiThread(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.stub.o.rh(java.lang.String, java.lang.String, android.os.Bundle, boolean):boolean");
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String v9() {
        return this.f173503d.f173416f.v9();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void z4(boolean z16) {
        this.f173503d.f173416f.z4(z16);
    }
}
