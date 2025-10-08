package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class w3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174652d;

    public w3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI) {
        this.f174652d = fTSWeAppBaseWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f174652d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
