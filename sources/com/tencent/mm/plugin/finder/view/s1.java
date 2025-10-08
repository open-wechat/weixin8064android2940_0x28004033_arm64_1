package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z1 f124972d;

    public s1(z1 z1Var) {
        this.f124972d = z1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z1 z1Var = this.f124972d;
        long j16 = z1Var.f125404g.getLong(1);
        Context context = z1Var.f125400c;
        kotlin.jvm.internal.o.g(context, "context");
        String str = String.format("https://mp.weixin.qq.com/promotion/res/htmledition/mobile/html/feedback.html?aid=%s&source=1022", Arrays.copyOf(new Object[]{ah0.v.t(j16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        z1Var.f125406i = 4;
        z1Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
