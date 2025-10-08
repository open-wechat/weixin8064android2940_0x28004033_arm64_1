package vz4;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public final class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f387678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387679e;

    public j(String str, nx4.c cVar) {
        this.f387678d = str;
        this.f387679e = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        String str = this.f387678d;
        intent.putExtra("rawUrl", str);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(this.f387679e.g(), "webview", ".ui.tools.WebViewUI", intent, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17509, 1, str);
    }
}
