package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCropAvatarUI f122105d;

    public t4(FinderCropAvatarUI finderCropAvatarUI) {
        this.f122105d = finderCropAvatarUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderCropAvatarUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f122105d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCropAvatarUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
