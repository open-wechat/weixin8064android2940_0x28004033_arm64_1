package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthAppDataUI f174108d;

    public f1(SDKOAuthAppDataUI sDKOAuthAppDataUI) {
        this.f174108d = sDKOAuthAppDataUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthAppDataUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vk4.b bVar = vk4.b.INSTANCE;
        SDKOAuthAppDataUI sDKOAuthAppDataUI = this.f174108d;
        bVar.a(sDKOAuthAppDataUI.f173600h, sDKOAuthAppDataUI.f173604o, 0, sDKOAuthAppDataUI.f173608s, 5, 1, 0);
        sDKOAuthAppDataUI.f173597e.d(-2, sDKOAuthAppDataUI.f173610u, sDKOAuthAppDataUI.B, sDKOAuthAppDataUI.D, sDKOAuthAppDataUI.A);
        sDKOAuthAppDataUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthAppDataUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
