package ty3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l0 {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("jumpToPage", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity$Companion");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        intent.setClass(context, SnsFlexibleVideoActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/SnsFlexibleVideoActivity$Companion", "jumpToPage", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/flexible/SnsFlexibleVideoActivity$Companion", "jumpToPage", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
        SnsMethodCalculate.markEndTimeMs("jumpToPage", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity$Companion");
    }
}
