package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.ComponentName;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.tencent.mm.plugin.webview.stub.WebViewStubService;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class r3 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f177352d;

    public r3(t3 t3Var) {
        this.f177352d = t3Var;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "onServiceConnected", null);
        t3 t3Var = this.f177352d;
        if (t3Var.f177369b == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "onServiceConnected, activity destroyed", null);
            return;
        }
        try {
            t3Var.f177371d = com.tencent.mm.plugin.webview.stub.t0.c(iBinder);
            t3Var.f177371d.Re(new s3(new WeakReference(t3Var.B)), t3Var.f177369b.hashCode());
            Bundle bundle = t3Var.f177375h;
            if (bundle != null) {
                t3Var.f177371d.ga(bundle, t3Var.f177369b.hashCode());
            }
            t3Var.K();
            t3Var.M();
            t3Var.T(t3Var.f177371d, t3Var.f177372e);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "addCallback fail, ex = %s", e16.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw onServiceDisconnected", null);
        t3 t3Var = this.f177352d;
        if (t3Var.f177369b.f197979x) {
            t3Var.f177371d = null;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "maybe mm process crash, try rebind service", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "tryBindService", null);
        MutableContextWrapper mutableContextWrapper = t3Var.f177368a;
        mutableContextWrapper.bindService(new Intent(mutableContextWrapper, (Class<?>) WebViewStubService.class), t3Var.A, 1);
    }
}
