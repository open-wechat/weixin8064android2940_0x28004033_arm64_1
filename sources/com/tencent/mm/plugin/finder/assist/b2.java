package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderCreateAccountStarterActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class b2 {
    public b2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, lf0.g gVar, boolean z16, pp2.m4 m4Var) {
        String string;
        Activity activityYa;
        kotlin.jvm.internal.o.g(context, "context");
        c2.f96573e = m4Var;
        if (!(context instanceof Activity) && (activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya()) != null) {
            context = activityYa;
        }
        Intent intent = new Intent(context, (Class<?>) FinderCreateAccountStarterActivity.class);
        if (gVar == null || (string = gVar.toString()) == null) {
            string = "";
        }
        intent.putExtra("param_extra_info", string);
        if (z16) {
            intent.putExtra("create_account_style", 1);
        }
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/FinderCreateAccountStarter$Companion", "showDialog", "(Landroid/content/Context;Lcom/tencent/mm/json/JSONObject;ZLcom/tencent/mm/plugin/findersdk/api/ICallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/FinderCreateAccountStarter$Companion", "showDialog", "(Landroid/content/Context;Lcom/tencent/mm/json/JSONObject;ZLcom/tencent/mm/plugin/findersdk/api/ICallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
