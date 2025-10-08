package com.tencent.mm.plugin.webview.ui.tools;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class bd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f173944d;

    /* renamed from: e */
    public final /* synthetic */ String f173945e;

    /* renamed from: f */
    public final /* synthetic */ int f173946f;

    /* renamed from: g */
    public final /* synthetic */ String f173947g;

    /* renamed from: h */
    public final /* synthetic */ boolean f173948h;

    /* renamed from: i */
    public final /* synthetic */ String f173949i;

    /* renamed from: m */
    public final /* synthetic */ ed f173950m;

    public bd(ed edVar, boolean z16, String str, int i16, String str2, boolean z17, String str3) {
        this.f173950m = edVar;
        this.f173944d = z16;
        this.f173945e = str;
        this.f173946f = i16;
        this.f173947g = str2;
        this.f173948h = z17;
        this.f173949i = str3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ed edVar = this.f173950m;
        WebViewUI webViewUI = edVar.f174070e;
        if (webViewUI == null || webViewUI.f173764h2 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (SystemClock.elapsedRealtime() - edVar.f174082q < 175) {
            edVar.f174074i.removeCallbacksAndMessages(null);
            edVar.f174070e.Z6();
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            edVar.f174082q = SystemClock.elapsedRealtime();
            edVar.f174074i.postDelayed(new ad(this), 175L);
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
