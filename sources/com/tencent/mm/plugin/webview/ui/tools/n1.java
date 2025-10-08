package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthFriendUI f175788d;

    public n1(SDKOAuthFriendUI sDKOAuthFriendUI) {
        this.f175788d = sDKOAuthFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthFriendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vk4.b bVar = vk4.b.INSTANCE;
        SDKOAuthFriendUI sDKOAuthFriendUI = this.f175788d;
        bVar.a(sDKOAuthFriendUI.f173618g, sDKOAuthFriendUI.f173624p, 0, sDKOAuthFriendUI.f173627s, sDKOAuthFriendUI.L6(), 1, 0);
        sDKOAuthFriendUI.f173616e.d(-2, sDKOAuthFriendUI.f173630v, sDKOAuthFriendUI.f173632x, sDKOAuthFriendUI.f173634z, sDKOAuthFriendUI.f173631w);
        sDKOAuthFriendUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthFriendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
