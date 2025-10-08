package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class p4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MPSmileyFooter f177331d;

    public p4(MPSmileyFooter mPSmileyFooter) {
        this.f177331d = mPSmileyFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/MPSmileyFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MPSmileyFooter mPSmileyFooter = this.f177331d;
        if (mPSmileyFooter.getVisibility() == 8) {
            mPSmileyFooter.setVisibility(0);
        }
        if (mPSmileyFooter.d()) {
            mPSmileyFooter.f176877g.h();
            mPSmileyFooter.f176877g.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/MPSmileyFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
