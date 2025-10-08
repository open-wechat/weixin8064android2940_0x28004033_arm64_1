package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174498d;

    public m(BaseSOSWebViewUI baseSOSWebViewUI) {
        this.f174498d = baseSOSWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174498d;
        if (x8.K0(baseSOSWebViewUI.O3)) {
            baseSOSWebViewUI.f174203b4.put("query", baseSOSWebViewUI.N9());
        } else {
            baseSOSWebViewUI.f174203b4.put("query", baseSOSWebViewUI.O3);
        }
        baseSOSWebViewUI.f174203b4.put("exittype", "5");
        baseSOSWebViewUI.V9();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
