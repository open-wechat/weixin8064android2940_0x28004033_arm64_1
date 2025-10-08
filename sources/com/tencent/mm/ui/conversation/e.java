package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.ServiceNotifySettingsUI;
import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194747d;

    public e(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI) {
        this.f194747d = appBrandServiceConversationFmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI = this.f194747d;
        Intent intent = new Intent(appBrandServiceConversationFmUI.getContext(), (Class<?>) ServiceNotifySettingsUI.class);
        intent.putExtra("mode", 1);
        intent.putExtra("scene_id", appBrandServiceConversationFmUI.mSceneId);
        AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI2 = this.f194747d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(appBrandServiceConversationFmUI2, arrayList.toArray(), "com/tencent/mm/ui/conversation/AppBrandServiceConversationUI$AppBrandServiceConversationFmUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        appBrandServiceConversationFmUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(appBrandServiceConversationFmUI2, "com/tencent/mm/ui/conversation/AppBrandServiceConversationUI$AppBrandServiceConversationFmUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
