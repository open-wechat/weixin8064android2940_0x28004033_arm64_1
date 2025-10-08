package bv3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public abstract class d0 {
    public static final int a(int i16) {
        SnsMethodCalculate.markStartTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        int iB = is4.a.b(a3.f181960a, i16);
        SnsMethodCalculate.markEndTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        return iB;
    }

    public static final float b(int i16) {
        SnsMethodCalculate.markStartTimeMs("getDpTextFloat", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        Context context = a3.f181960a;
        float fQ = is4.a.q(context);
        if (oj.M(fQ, is4.a.u(context)) || oj.M(fQ, is4.a.v(context))) {
            fQ = is4.a.t(context);
        }
        float fG = is4.a.g(a3.f181960a) * i16 * fQ;
        SnsMethodCalculate.markEndTimeMs("getDpTextFloat", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        return fG;
    }

    public static final String c(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getStringId", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        kotlin.jvm.internal.o.g(snsInfo, "<this>");
        String strV = pw3.x0.V(snsInfo);
        kotlin.jvm.internal.o.f(strV, "getSnsStringId(...)");
        SnsMethodCalculate.markEndTimeMs("getStringId", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        return strV;
    }

    public static final boolean d(Context context, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("startActivitySafely", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        kotlin.jvm.internal.o.g(context, "<this>");
        kotlin.jvm.internal.o.g(intent, "intent");
        boolean z16 = false;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/utils/ContextExtKt", "startActivitySafely", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/sns/ad/utils/ContextExtKt", "startActivitySafely", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            z16 = true;
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("startActivitySafely", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
        return z16;
    }
}
