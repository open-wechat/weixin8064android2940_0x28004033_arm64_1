package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import wq4.r8;

/* loaded from: classes13.dex */
public final class y4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f177440d;

    public y4(y5 y5Var) {
        this.f177440d = y5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y5 y5Var = this.f177440d;
        boolean z16 = y5Var.f177442J;
        MMEditText mMEditText = y5Var.A;
        if (z16) {
            String string = mMEditText.getText().toString();
            gj4.m mVar = y5Var.getWebView().f173806x0;
            if (mVar != null) {
                mVar.x0(1, string, 1);
            }
        } else {
            y5Var.getWebView().hideVKB();
            if (y5Var.getSayFooter().d()) {
                MPSmileyFooter sayFooter = y5Var.getSayFooter();
                sayFooter.f176877g.h();
                sayFooter.f176877g.setVisibility(8);
                sayFooter.setVisibility(8);
            }
            r8 r8Var = new r8();
            r8Var.f408838e = mMEditText.getText().toString();
            r8Var.f408840g = 1;
            int i16 = y5Var.L;
            if (i16 != 0) {
                r8Var.f408840g = 3;
                r8Var.f408841h = i16;
            }
            y5Var.r(r8Var);
            vj4.a.c(10);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
