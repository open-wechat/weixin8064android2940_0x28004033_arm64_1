package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f134275d;

    public a2(f2 f2Var) {
        this.f134275d = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e2 e2Var = (e2) view.getTag();
        if (e2Var.f134317c) {
            e2Var.f134317c = false;
        } else {
            e2Var.f134317c = true;
        }
        TextView textView = (TextView) view;
        f2 f2Var = this.f134275d;
        f2Var.getClass();
        e2 e2Var2 = (e2) textView.getTag();
        textView.setTextSize(0, f2Var.getContext().getResources().getDimension(R.dimen.f37233xb) * is4.a.q(f2Var.getContext()));
        boolean z16 = e2Var2.f134317c;
        Context context = f2Var.f134334h;
        if (z16) {
            textView.setBackgroundResource(f2Var.K);
            textView.setTextColor(context.getResources().getColor(f2Var.L));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            textView.setBackgroundResource(f2Var.I);
            textView.setTextColor(context.getResources().getColor(f2Var.f134329J));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
