package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class xc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f177473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yb0.m2 f177474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ed f177475f;

    public xc(ed edVar, View view, yb0.m2 m2Var) {
        this.f177475f = edVar;
        this.f177473d = view;
        this.f177474e = m2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f177473d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        yb0.m2 m2Var = this.f177474e;
        if (m2Var instanceof com.tencent.mm.plugin.webview.core.q0) {
            ed edVar = this.f177475f;
            if (edVar.f174072g.f171720p) {
                float f16 = ((com.tencent.mm.plugin.webview.core.q0) m2Var).f171902l.f270535c;
                View view3 = this.f177473d;
                view3.getViewTreeObserver().addOnGlobalLayoutListener(new yc(edVar, view3, f16));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
