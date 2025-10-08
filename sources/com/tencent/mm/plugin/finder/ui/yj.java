package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class yj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ck f122291d;

    public yj(ck ckVar) {
        this.f122291d = ckVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/MaasAlbumTemplateHelper$refreshMaasPermissionTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ck.b(this.f122291d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/MaasAlbumTemplateHelper$refreshMaasPermissionTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
