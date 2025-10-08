package com.tencent.mm.ui.widget.dialog;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f198583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f198584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f198585f;

    public r(g0 g0Var, c0 c0Var, ImageView imageView) {
        this.f198585f = g0Var;
        this.f198583d = c0Var;
        this.f198584e = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMAlertDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f198583d;
        if (c0Var != null) {
            c0Var.a(true);
        }
        ImageView imageView = this.f198584e;
        boolean zIsSelected = imageView.isSelected();
        g0 g0Var = this.f198585f;
        if (zIsSelected) {
            g0Var.C.startAnimation(g0Var.f198400J);
            g0Var.f198400J.setAnimationListener(new j(this));
            ObjectAnimator.ofFloat(imageView, "rotation", 180.0f, 0.0f).setDuration(200L).start();
            imageView.setSelected(false);
        } else {
            g0Var.C.startAnimation(g0Var.H);
            g0Var.H.setAnimationListener(new k(this));
            ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 180.0f).setDuration(200L).start();
            imageView.setSelected(true);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMAlertDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
