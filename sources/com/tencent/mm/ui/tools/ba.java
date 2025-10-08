package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class ba implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197051d;

    public ba(ShowVideoUI showVideoUI) {
        this.f197051d = showVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ShowVideoUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ShowVideoUI showVideoUI = this.f197051d;
        if (showVideoUI.f196988y != null) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Pa(showVideoUI, showVideoUI.f196988y, 2, 2, 4, new HashMap());
        }
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).sa(showVideoUI, showVideoUI.f196988y, 2, "pic_video_close");
        showVideoUI.Q6();
        ie0.a.h(this, "com/tencent/mm/ui/tools/ShowVideoUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
