package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174314d;

    public a1(FTSBaseWebViewUI fTSBaseWebViewUI) {
        this.f174314d = fTSBaseWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSBaseWebViewUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f174314d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSBaseWebViewUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
