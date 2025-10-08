package com.tencent.mm.feature.lite;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f63289d;

    public m(n nVar) {
        this.f63289d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f63289d;
        i40.f0 f0Var = nVar.f63293d;
        if (f0Var != null) {
            f0Var.fail();
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.wechat.com"));
        Context context = nVar.f63294e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/lite/LiteAppFeatureService$13$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/lite/LiteAppFeatureService$13$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
