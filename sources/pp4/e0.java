package pp4;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ji1.l0;

/* loaded from: classes6.dex */
public class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RequestFloatWindowPermissionDialog f329713d;

    public e0(RequestFloatWindowPermissionDialog requestFloatWindowPermissionDialog) {
        this.f329713d = requestFloatWindowPermissionDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        RequestFloatWindowPermissionDialog requestFloatWindowPermissionDialog = this.f329713d;
        requestFloatWindowPermissionDialog.f179230g = true;
        l0 l0Var = RequestFloatWindowPermissionDialog.f179227i;
        if (l0Var != null) {
            l0Var.d();
            RequestFloatWindowPermissionDialog.f179227i = null;
        }
        if (eo.h.c(23)) {
            try {
                if (!x8.K0((String) Settings.class.getField("ACTION_MANAGE_OVERLAY_PERMISSION").get(Settings.class))) {
                    requestFloatWindowPermissionDialog.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + a3.f181961b)), 1234);
                    return;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.RequestFloatWindowPermissionDialog", "getField:ACTION_MANAGE_OVERLAY_PERMISSION! Error:%s, etype:%s", e16.getMessage(), e16.getClass().getCanonicalName());
            }
        }
        String string = requestFloatWindowPermissionDialog.getString(R.string.fb_);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        oq4.l.j(requestFloatWindowPermissionDialog, "webview", ".ui.tools.WebViewUI", intent, null);
        requestFloatWindowPermissionDialog.finish();
    }
}
