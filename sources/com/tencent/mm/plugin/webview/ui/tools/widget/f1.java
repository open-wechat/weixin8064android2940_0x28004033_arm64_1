package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f177048d;

    public f1(m1 m1Var) {
        this.f177048d = m1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/HalfScreenWebView$initActionBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m1 m1Var = this.f177048d;
        if (m1Var.E().canGoBack()) {
            int i16 = m1Var.f177235s.f177259f;
            if (i16 != 1) {
                if (i16 == 0) {
                    WeImageView weImageView = m1Var.B;
                    if (kotlin.jvm.internal.o.a(weImageView != null ? Float.valueOf(weImageView.getRotation()) : null, 180.0f)) {
                    }
                }
                m1Var.cancel();
            }
            m1Var.E().goBack();
        } else {
            m1Var.cancel();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/HalfScreenWebView$initActionBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
