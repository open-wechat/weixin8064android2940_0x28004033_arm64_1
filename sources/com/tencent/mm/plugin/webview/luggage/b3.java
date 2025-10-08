package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f172116d;

    public b3(w3 w3Var) {
        this.f172116d = w3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/luggage/LuggageWebViewLongClickHelper$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w3 w3Var = this.f172116d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = w3Var.f172635h;
        if (i1Var != null && i1Var.i()) {
            w3Var.f172635h.t();
        }
        w3Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        bundle.putString("preUsername", w3Var.f172637j.f443453n.getString("preUsername"));
        bundle.putString("preChatName", w3Var.f172637j.f443453n.getString("preChatName"));
        bundle.putString("rawUrl", w3Var.f172637j.s());
        String string = w3Var.f172637j.f443453n.getString("pre_username");
        if (string == null || !com.tencent.mm.plugin.webview.luggage.util.g.c(string)) {
            bundle.putString("pre_username", w3Var.f172637j.f443453n.getString(com.tencent.mm.ui.x2.f199147p));
        } else {
            bundle.putString("pre_username", string);
        }
        bundle.putString("result", w3Var.f172628a);
        String strSubstring = w3Var.f172628a;
        if (x8.K0(strSubstring)) {
            strSubstring = "";
        } else if (strSubstring.length() > 1024) {
            strSubstring = strSubstring.substring(0, 1024);
        }
        bundle.putString("imageUrl", strSubstring);
        bundle.putString("url", w3Var.f172637j.u());
        bundle.putInt("codeType", w3Var.f172630c);
        bundle.putInt("codeVersion", w3Var.f172631d);
        if (w3Var.f172629b != null) {
            String strMa = ((v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class))).ma(String.valueOf(System.currentTimeMillis()));
            w6.S(strMa, w3Var.f172629b);
            bundle.putString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strMa);
            w3Var.f172629b = null;
        }
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, LuggageWebViewLongClickHelper$QBarLogicTask.class, null);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/luggage/LuggageWebViewLongClickHelper$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
