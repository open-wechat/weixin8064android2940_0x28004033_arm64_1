package x61;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f420951d = new l0();

    public l0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context context = (Context) obj;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
        boolean z16 = true;
        boolean z17 = false;
        if (x8.I0(context, intent, true, false)) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiOpenSystemSetting$Companion$openActions$2$2", "invoke", "(Landroid/content/Context;)Ljava/lang/Boolean;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiOpenSystemSetting$Companion$openActions$2$2", "invoke", "(Landroid/content/Context;)Ljava/lang/Boolean;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrand.JsApiOpenSystemSetting", e16, "", new Object[0]);
                z16 = false;
            }
            z17 = z16;
        }
        return Boolean.valueOf(z17);
    }
}
