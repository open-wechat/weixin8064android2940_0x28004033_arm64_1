package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class q9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197378d;

    public q9(ShowImageUI showImageUI) {
        this.f197378d = showImageUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ShowImageUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ShowImageUI.f196944u;
        ShowImageUI showImageUI = this.f197378d;
        showImageUI.getClass();
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).sa(showImageUI, showImageUI.f196951n, 2, "pic_video_three_dot");
        showImageUI.f196957t = 2;
        showImageUI.Q6();
        ie0.a.h(this, "com/tencent/mm/ui/tools/ShowImageUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
