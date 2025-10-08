package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ca implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197071d;

    public ca(ShowVideoUI showVideoUI) {
        this.f197071d = showVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ShowVideoUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ShowVideoUI showVideoUI = this.f197071d;
        showVideoUI.L = 2;
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).sa(showVideoUI, showVideoUI.f196988y, 2, "pic_video_three_dot");
        showVideoUI.N6();
        ie0.a.h(this, "com/tencent/mm/ui/tools/ShowVideoUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
