package com.tencent.mm.plugin.appbrand.ipc;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class k implements DialogInterface.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandProcessProxyUI f74002e;

    public k(AppBrandProcessProxyUI appBrandProcessProxyUI, String str) {
        this.f74002e = appBrandProcessProxyUI;
        this.f74001d = str;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        boolean zK0 = x8.K0(this.f74001d);
        AppBrandProcessProxyUI appBrandProcessProxyUI = this.f74002e;
        if (!zK0) {
            m mVar = appBrandProcessProxyUI.f73943p;
            com.tencent.mm.ui.widget.dialog.g0 g0Var = appBrandProcessProxyUI.f73942o;
            mVar.a(-3);
            dialogInterface.dismiss();
        }
        appBrandProcessProxyUI.K6(null);
        return false;
    }
}
