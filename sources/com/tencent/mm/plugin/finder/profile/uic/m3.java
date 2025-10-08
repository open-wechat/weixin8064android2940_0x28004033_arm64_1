package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f117115d;

    public m3(View view) {
        this.f117115d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.a aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$justWatchedLayout$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f117115d;
        Object tag = view2.getTag(R.id.rld);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue == 10) {
            Object tag2 = view2.getTag(R.id.rlb);
            aVar = kotlin.jvm.internal.m0.f(tag2, 0) ? (di5.a) tag2 : null;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (iIntValue == 11) {
            Object tag3 = view2.getTag(R.id.rlc);
            aVar = kotlin.jvm.internal.m0.f(tag3, 0) ? (di5.a) tag3 : null;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$justWatchedLayout$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
