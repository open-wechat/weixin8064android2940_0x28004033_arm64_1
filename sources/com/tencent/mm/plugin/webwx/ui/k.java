package com.tencent.mm.plugin.webwx.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177827d;

    public k(ExtDeviceWXLoginUI extDeviceWXLoginUI) {
        this.f177827d = extDeviceWXLoginUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExtDeviceWXLoginUI extDeviceWXLoginUI = this.f177827d;
        m2.j("MicroMsg.ExtDeviceWXLoginUI", "spam url %s", extDeviceWXLoginUI.f177783u);
        if (extDeviceWXLoginUI.f177770e != 0 || x8.K0(extDeviceWXLoginUI.f177783u)) {
            extDeviceWXLoginUI.N6();
        } else {
            String str = extDeviceWXLoginUI.f177783u;
            extDeviceWXLoginUI.E = true;
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            intent.putExtra("needRedirect", false);
            intent.putExtra("neverGetA8Key", true);
            intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
            intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
            oq4.l.n(extDeviceWXLoginUI, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, CodecError.DEQUEUEOUTPUTBUFFER_CODEC_EXCEPTION);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
