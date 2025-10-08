package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes2.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f198611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f198612e;

    public u3(d5 d5Var, View.OnClickListener onClickListener) {
        this.f198611d = d5Var;
        this.f198612e = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMTipsBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f198611d.dismiss();
        View.OnClickListener onClickListener = this.f198612e;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMTipsBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
