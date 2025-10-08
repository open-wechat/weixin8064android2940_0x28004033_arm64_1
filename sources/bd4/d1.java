package bd4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.voip.floatcard.VoipFloatCardPermissionDialog;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d1 {
    public d1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) VoipFloatCardPermissionDialog.class);
        intent.addFlags(805306368);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/VoipFloatCardPermissionDialog$Companion", "showDialog", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/voip/floatcard/VoipFloatCardPermissionDialog$Companion", "showDialog", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
