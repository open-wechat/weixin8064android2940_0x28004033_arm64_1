package com.tencent.mm.plugin.appbrand.ui;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes7.dex */
public class s6 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public boolean f84975a = false;

    /* renamed from: b */
    public final /* synthetic */ AppBrandProcessShareMessageProxyUI f84976b;

    public s6(AppBrandProcessShareMessageProxyUI appBrandProcessShareMessageProxyUI) {
        this.f84976b = appBrandProcessShareMessageProxyUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            b(-1, str);
        } else {
            b(-2, null);
        }
    }

    public final void b(int i16, String str) {
        Bundle bundle;
        if (this.f84975a) {
            return;
        }
        this.f84975a = true;
        ResultReceiver resultReceiver = (ResultReceiver) this.f84976b.getIntent().getParcelableExtra("key_result_receiver");
        if (resultReceiver != null) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                bundle = null;
            } else {
                bundle = new Bundle();
                bundle.putString(StateEvent.Name.MESSAGE, str);
            }
            resultReceiver.send(i16, bundle);
        }
    }
}
