package com.tencent.mm.plugin.voip.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final /* synthetic */ class t0$$b implements di5.l {
    @Override // di5.l
    public final Object invoke(Object obj) {
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add((Intent) obj);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/voip/ui/VoipMiniViewManager", "lambda$routToFlutterVoip$0", "(Landroid/content/Intent;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/voip/ui/VoipMiniViewManager", "lambda$routToFlutterVoip$0", "(Landroid/content/Intent;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return null;
    }
}
