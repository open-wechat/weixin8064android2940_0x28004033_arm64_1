package b51;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.report.service.g0;
import m90.f;

/* loaded from: classes8.dex */
public class a implements f {
    public a(c cVar) {
    }

    @Override // m90.f
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            g0.INSTANCE.c(15789, Integer.valueOf(i16), 0, str);
            PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("key_sendtodesktop_no_more_show_permission_notify_dialog", true).apply();
        }
    }
}
