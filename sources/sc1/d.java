package sc1;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Activity srcActivity, Class dstActivityClass) {
        kotlin.jvm.internal.o.g(srcActivity, "srcActivity");
        kotlin.jvm.internal.o.g(dstActivityClass, "dstActivityClass");
        m2.j("MicroMsg.AppBrandPrivacyManagePage", "start", null);
        Intent intent = new Intent(srcActivity, (Class<?>) dstActivityClass);
        rc1.c.c(intent, AppBrandPrivacyManagePage.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(srcActivity, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage$Companion", "start", "(Landroid/app/Activity;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        srcActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(srcActivity, "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage$Companion", "start", "(Landroid/app/Activity;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
