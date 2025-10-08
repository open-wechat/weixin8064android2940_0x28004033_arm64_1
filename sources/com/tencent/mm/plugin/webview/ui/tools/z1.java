package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.yl4;

/* loaded from: classes6.dex */
public class z1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yl4 f177501d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f177502e;

    public z1(b2 b2Var, yl4 yl4Var, ImageView imageView) {
        this.f177501d = yl4Var;
        this.f177502e = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$LoginAuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yl4 yl4Var = this.f177501d;
        int i16 = yl4Var.f415318f;
        ImageView imageView = this.f177502e;
        if (i16 == 2) {
            imageView.setImageResource(R.drawable.or);
            yl4Var.f415318f = 1;
        } else if (i16 == 1) {
            imageView.setImageResource(R.raw.checkbox_selected_small);
            yl4Var.f415318f = 2;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI$LoginAuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
