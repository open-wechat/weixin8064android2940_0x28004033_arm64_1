package jo;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes4.dex */
public class f implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281539a = 0;

    static {
        so4.b.b(new f(), "//diag");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        Arrays.toString(strArr);
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.performance.diagnostic.DiagnosticSettingsUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/console/command/DiagnosticCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/console/command/DiagnosticCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
