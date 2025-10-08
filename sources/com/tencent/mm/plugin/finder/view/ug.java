package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ug implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vg f125133d;

    public ug(vg vgVar) {
        this.f125133d = vgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initSecondPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vg vgVar = this.f125133d;
        di5.l lVar = vgVar.f125183g;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(vgVar.f125181e));
        }
        if (com.tencent.mm.sdk.platformtools.x8.L0(vgVar.f125187k)) {
            Context context = vgVar.f125179c;
            tw4.u7.h(context, context.getResources().getString(R.string.f47228cp1));
        } else {
            Context context2 = vgVar.f125179c;
            tw4.u7.h(context2, context2.getResources().getString(R.string.f47230cp3));
        }
        vgVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initSecondPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
