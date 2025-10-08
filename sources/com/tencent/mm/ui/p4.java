package com.tencent.mm.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreV2UI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class p4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f196343d;

    public p4(FindMoreFriendsUI findMoreFriendsUI) {
        this.f196343d = findMoreFriendsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/FindMoreFriendsUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FindMoreFriendsUI findMoreFriendsUI = this.f196343d;
        Intent intent = new Intent(this.f196343d.getContext(), (Class<?>) SettingsManageFindMoreV2UI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(findMoreFriendsUI, arrayList2.toArray(), "com/tencent/mm/ui/FindMoreFriendsUI$19", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        findMoreFriendsUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(findMoreFriendsUI, "com/tencent/mm/ui/FindMoreFriendsUI$19", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/ui/FindMoreFriendsUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
