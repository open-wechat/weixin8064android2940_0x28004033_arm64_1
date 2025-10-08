package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f177477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthOtherUI f177478e;

    public y1(SDKOAuthOtherUI sDKOAuthOtherUI, boolean z16, int i16, int i17) {
        this.f177478e = sDKOAuthOtherUI;
        this.f177477d = z16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vk4.b bVar = vk4.b.INSTANCE;
        SDKOAuthOtherUI sDKOAuthOtherUI = this.f177478e;
        bVar.a(sDKOAuthOtherUI.f173646h, sDKOAuthOtherUI.f173651p, 0, sDKOAuthOtherUI.f173654s, 4, 1, 0);
        if (this.f177477d) {
            sDKOAuthOtherUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "user disagree + but must agree => cancel", null);
            sDKOAuthOtherUI.f173643e.d(-4, sDKOAuthOtherUI.f173656u, sDKOAuthOtherUI.f173658w, sDKOAuthOtherUI.f173660y, sDKOAuthOtherUI.f173657v);
        } else {
            sDKOAuthOtherUI.K6(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
