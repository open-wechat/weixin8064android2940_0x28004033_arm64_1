package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCropAvatarUI f122059d;

    public s4(FinderCropAvatarUI finderCropAvatarUI) {
        this.f122059d = finderCropAvatarUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderCropAvatarUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WxMediaCropLayout wxMediaCropLayout = this.f122059d.f120871t;
        if (wxMediaCropLayout == null) {
            kotlin.jvm.internal.o.o("roundCropLayout");
            throw null;
        }
        wxMediaCropLayout.i();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCropAvatarUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
