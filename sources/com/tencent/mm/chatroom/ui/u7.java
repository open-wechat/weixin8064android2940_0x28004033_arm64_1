package com.tencent.mm.chatroom.ui;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class u7 {
    public static void a(Activity activity, String str, boolean z16) {
        if (z16) {
            Intent intent = new Intent(activity, (Class<?>) RoomUpgradeUI.class);
            intent.setFlags(603979776);
            intent.putExtra("room_name", str);
            Intent intent2 = new Intent();
            intent2.setClassName(activity, "com.tencent.mm.plugin.account.ui.bind.BindMobileUI");
            intent2.putExtra("is_bind_for_chatroom_upgrade", true);
            MMWizardActivity.P6(activity, intent2, intent);
            return;
        }
        Intent intent3 = new Intent(activity, (Class<?>) RoomUpgradeUI.class);
        intent3.setFlags(603979776);
        intent3.putExtra("room_name", str);
        intent3.putExtra("announce_ok", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent3);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/chatroom/ui/RoomUpgradeHelper", "goUpgrade", "(Landroid/app/Activity;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/chatroom/ui/RoomUpgradeHelper", "goUpgrade", "(Landroid/app/Activity;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
