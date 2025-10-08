package as2;

import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.l3;

/* loaded from: classes6.dex */
public final class j implements l3 {

    /* renamed from: a */
    public final /* synthetic */ ForceNotifyAcceptUI f8946a;

    public j(ForceNotifyAcceptUI forceNotifyAcceptUI) {
        this.f8946a = forceNotifyAcceptUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() throws IllegalAccessException, IllegalArgumentException {
        boolean zC = eo.h.c(23);
        ForceNotifyAcceptUI forceNotifyAcceptUI = this.f8946a;
        if (zC) {
            try {
                Object obj = Settings.class.getField("ACTION_MANAGE_OVERLAY_PERMISSION").get(Settings.class);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                if (!x8.K0((String) obj)) {
                    forceNotifyAcceptUI.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + a3.f181961b)), forceNotifyAcceptUI.f129135f);
                    return;
                }
            } catch (Exception unused) {
            }
        }
        String string = forceNotifyAcceptUI.getString(R.string.fb_);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        oq4.l.j(forceNotifyAcceptUI, "webview", ".ui.tools.WebViewUI", intent, null);
        forceNotifyAcceptUI.finish();
    }
}
