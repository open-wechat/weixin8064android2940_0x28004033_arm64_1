package com.tencent.mm.plugin.appbrand.ipc;

import android.content.DialogInterface;
import android.support.v4.os.ResultReceiver;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;

/* loaded from: classes8.dex */
public class m implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f74007d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandProcessProxyUI f74008e;

    public m(AppBrandProcessProxyUI appBrandProcessProxyUI, AppBrandProcessProxyUI.AnonymousClass1 anonymousClass1) {
        this.f74008e = appBrandProcessProxyUI;
    }

    public final void a(int i16) {
        if (this.f74007d) {
            return;
        }
        this.f74007d = true;
        ResultReceiver resultReceiver = (ResultReceiver) this.f74008e.getIntent().getParcelableExtra("key_result_receiver");
        if (resultReceiver != null) {
            resultReceiver.b(i16, null);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a(i16);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        a(-2);
        this.f74008e.K6(null);
    }
}
