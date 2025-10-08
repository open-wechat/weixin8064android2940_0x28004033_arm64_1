package com.tencent.mm.plugin.finder.ui.promotion;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.ki;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ki f121932d;

    public b(ki kiVar) {
        this.f121932d = kiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUI$Companion$openDrawer$drawer$1$createHeaderComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f121932d.C3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUI$Companion$openDrawer$drawer$1$createHeaderComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
