package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.jk0;

/* loaded from: classes6.dex */
public final class r0 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jk0 f176640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OpenSdkFaceDetectInfoLayout f176641e;

    public r0(jk0 jk0Var, OpenSdkFaceDetectInfoLayout openSdkFaceDetectInfoLayout) {
        this.f176640d = jk0Var;
        this.f176641e = openSdkFaceDetectInfoLayout;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/OpenSdkFaceDetectInfoLayout$initPrompt$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        jk0 jk0Var = this.f176640d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(jk0Var.f402475e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenSdkFaceDetectInfoLayout", "promptInfo url is null", null);
        } else {
            String url = jk0Var.f402475e;
            kotlin.jvm.internal.o.f(url, "url");
            int i16 = OpenSdkFaceDetectInfoLayout.f173588n;
            OpenSdkFaceDetectInfoLayout openSdkFaceDetectInfoLayout = this.f176641e;
            openSdkFaceDetectInfoLayout.getClass();
            if (com.tencent.mm.sdk.platformtools.x8.K0(url)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenSdkFaceDetectInfoLayout", "jumpToWebView url is null", null);
            } else {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", url);
                intent.putExtra("showShare", false);
                intent.putExtra("geta8key_username", nt0.w1.s());
                oq4.l.j(openSdkFaceDetectInfoLayout.getActivityContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/OpenSdkFaceDetectInfoLayout$initPrompt$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        kotlin.jvm.internal.o.g(textPaint, "textPaint");
        textPaint.setColor(this.f176641e.getResources().getColor(R.color.f36137vo));
    }
}
