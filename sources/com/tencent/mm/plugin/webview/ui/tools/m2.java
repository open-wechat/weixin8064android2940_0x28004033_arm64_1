package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;
import wq4.jj5;
import wq4.yl4;

/* loaded from: classes6.dex */
public class m2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yl4 f175619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jj5 f175620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f175621f;

    public m2(SDKOAuthUI sDKOAuthUI, yl4 yl4Var, jj5 jj5Var) {
        this.f175621f = sDKOAuthUI;
        this.f175619d = yl4Var;
        this.f175620e = jj5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "fillNewOauthPage click disagreeBtn", null);
        SDKOAuthUI.K6(this.f175621f, this.f175619d, this.f175620e, false);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
