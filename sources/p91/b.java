package p91;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.luggage.export.wmpf.WMPFQRCodeDetectProxyUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {
    public b(i iVar) {
    }

    public final void a(Context context, String qrcodePath) {
        o.g(qrcodePath, "qrcodePath");
        Intent intentPutExtra = new Intent(context == null ? a3.f181960a : context, (Class<?>) WMPFQRCodeDetectProxyUI.class).addFlags(268435456).putExtra("KEY_QRCODE_PATH", qrcodePath);
        if (context == null) {
            context = a3.f181960a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/luggage/export/wmpf/WMPFQRCodeDetectProxyUI$Companion", "waitFor", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/appbrand/luggage/export/wmpf/WMPFQRCodeDetectProxyUI$Companion", "waitFor", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
