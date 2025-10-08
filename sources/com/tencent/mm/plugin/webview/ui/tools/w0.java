package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class w0 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QRCodeIntroductionWebViewUI f176813a;

    public w0(QRCodeIntroductionWebViewUI qRCodeIntroductionWebViewUI) {
        this.f176813a = qRCodeIntroductionWebViewUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        QRCodeIntroductionWebViewUI qRCodeIntroductionWebViewUI = this.f176813a;
        if (i16 == 0) {
            qRCodeIntroductionWebViewUI.f173806x0.h0(null, 0);
            return;
        }
        if (i16 != 1) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(qRCodeIntroductionWebViewUI.t7()));
        QRCodeIntroductionWebViewUI qRCodeIntroductionWebViewUI2 = this.f176813a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(qRCodeIntroductionWebViewUI2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/QRCodeIntroductionWebViewUI$3", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        qRCodeIntroductionWebViewUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(qRCodeIntroductionWebViewUI2, "com/tencent/mm/plugin/webview/ui/tools/QRCodeIntroductionWebViewUI$3", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
