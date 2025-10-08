package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes6.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165098d;

    public s0(j jVar) {
        this.f165098d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jC = kc.c();
        j jVar = this.f165098d;
        if (jC - jVar.f165025u < 300) {
            try {
                WebSearchWebView webSearchWebView = jVar.f165009i;
                if (webSearchWebView != null && webSearchWebView.getView() != null) {
                    jVar.f165009i.getView().scrollTo(jVar.f165009i.getView().getScrollX(), 0);
                }
            } catch (Throwable unused) {
            }
        }
        jVar.f165025u = jC;
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
