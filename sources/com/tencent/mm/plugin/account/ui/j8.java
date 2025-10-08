package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class j8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFBFriendUI f69633d;

    public j8(MMFBFriendUI mMFBFriendUI) {
        this.f69633d = mMFBFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MMFBFriendUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMFBFriendUI mMFBFriendUI = this.f69633d;
        Intent intent = new Intent(this.f69633d, (Class<?>) MMFBAuthUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(mMFBFriendUI, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/MMFBFriendUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFBFriendUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(mMFBFriendUI, "com/tencent/mm/plugin/account/ui/MMFBFriendUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MMFBFriendUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
