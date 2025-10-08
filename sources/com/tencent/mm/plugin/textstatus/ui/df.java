package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class df {
    public df(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, String userName, b64.f fVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        TextStatusShowStatusCardUI.f163755h = fVar;
        TextStatusShowStatusCardUI.f163757m = TextStatusShowStatusCardUI.f163757m;
        TextStatusShowStatusCardUI.f163756i = userName;
        Intent intent = new Intent(context, (Class<?>) TextStatusShowStatusCardUI.class);
        intent.putExtra("KEY_ACTION", 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusShowStatusCardUI$Companion", "startForShowLikeHistory", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusShowStatusCardUI$Companion", "startForShowLikeHistory", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
