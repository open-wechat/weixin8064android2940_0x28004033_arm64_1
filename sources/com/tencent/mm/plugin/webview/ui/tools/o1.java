package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;
import wq4.yl4;

/* loaded from: classes6.dex */
public class o1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yl4 f176558d;

    /* renamed from: e */
    public final /* synthetic */ SDKOAuthFriendUI f176559e;

    public o1(SDKOAuthFriendUI sDKOAuthFriendUI, yl4 yl4Var) {
        this.f176559e = sDKOAuthFriendUI;
        this.f176558d = yl4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthFriendUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vk4.b bVar = vk4.b.INSTANCE;
        SDKOAuthFriendUI sDKOAuthFriendUI = this.f176559e;
        bVar.a(sDKOAuthFriendUI.f173618g, sDKOAuthFriendUI.f173624p, 1, sDKOAuthFriendUI.f173627s, sDKOAuthFriendUI.L6(), 1, 0);
        SDKOAuthFriendUI.K6(sDKOAuthFriendUI, true, this.f176558d);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthFriendUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
