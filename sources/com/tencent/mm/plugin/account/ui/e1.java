package com.tencent.mm.plugin.account.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class e1 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ CustomTabMainActivity f69494a;

    public e1(CustomTabMainActivity customTabMainActivity) {
        this.f69494a = customTabMainActivity;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intent intent2 = new Intent(this.f69494a, (Class<?>) CustomTabMainActivity.class);
        intent2.setAction(com.tencent.mm.ui.mmfb.sdk.l.f196066j);
        String str = com.tencent.mm.ui.mmfb.sdk.l.f196062f;
        intent2.putExtra(str, intent.getStringExtra(str));
        intent2.addFlags(603979776);
        CustomTabMainActivity customTabMainActivity = this.f69494a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(customTabMainActivity, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/CustomTabMainActivity$1", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        customTabMainActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(customTabMainActivity, "com/tencent/mm/plugin/account/ui/CustomTabMainActivity$1", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
