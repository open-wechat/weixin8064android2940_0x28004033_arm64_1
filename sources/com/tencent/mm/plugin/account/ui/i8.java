package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class i8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFBFriendUI f69601d;

    public i8(MMFBFriendUI mMFBFriendUI) {
        this.f69601d = mMFBFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MMFBFriendUI mMFBFriendUI = this.f69601d;
        Intent intent = new Intent(this.f69601d, (Class<?>) InviteMMFBFriendsUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMFBFriendUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MMFBFriendUI$8", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFBFriendUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMFBFriendUI, "com/tencent/mm/plugin/account/ui/MMFBFriendUI$8", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
