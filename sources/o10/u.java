package o10;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.fts.logic.e2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

@cv4.b
/* loaded from: classes9.dex */
public class u extends bv4.w implements q10.q {
    public String aa(String str) {
        if (str == null) {
            HashMap map = es2.n.f223678a;
            return null;
        }
        String lowerCase = es2.n.a(str).toLowerCase();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < lowerCase.length(); i16++) {
            char cCharAt = lowerCase.charAt(i16);
            if (es2.s.a(cCharAt)) {
                String[] strArr = (String[]) es2.s.f223703l.get(String.valueOf(cCharAt));
                if (strArr == null || strArr.length <= 0 || strArr[0].length() < 1) {
                    arrayList.add("\u2001");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(strArr[0]);
                    arrayList.add(x8.c1(arrayList2, "\u200f"));
                }
            } else {
                arrayList.add(String.valueOf(lowerCase.charAt(i16)));
            }
        }
        return x8.c1(arrayList, "\u200d");
    }

    public void da(Context context, String str, Intent intent, Bundle bundle) throws ClassNotFoundException {
        HashMap map = es2.n.f223678a;
        if (intent == null) {
            try {
                intent = new Intent();
            } catch (Exception e16) {
                m2.e("MicroMsg.FTS.FTSApiLogic", "Class Not Found when startActivity %s", e16);
                return;
            }
        }
        if (str.startsWith(".")) {
            str = "com.tencent.mm.plugin.fts".concat(str);
        }
        intent.setClassName(a3.f181961b, str);
        Class.forName(str, false, context.getClassLoader());
        if (context instanceof Activity) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundle);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            context.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(1));
            ie0.a.f(context, "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            return;
        }
        intent.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundle);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        context.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
        ie0.a.f(context, "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
    }

    public void fa(int i16) {
        e2 e2Var;
        com.tencent.mm.plugin.fts.d0 d0Var = (com.tencent.mm.plugin.fts.d0) n0.c(com.tencent.mm.plugin.fts.d0.class);
        synchronized (d0Var.f129200x) {
            e2Var = (e2) d0Var.f129200x.get(3);
        }
        if (e2Var != null) {
            e2Var.k(i16);
        }
    }
}
