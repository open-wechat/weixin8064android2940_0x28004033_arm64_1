package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.view.FinderLiveDarkModePicker;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class xd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f113629d;

    public xd(yd ydVar) {
        this.f113629d = ydVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansAnnouncementLevelSettingPanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yd ydVar = this.f113629d;
        di5.l lVar = ydVar.f113691h;
        if (lVar != null) {
            FinderLiveDarkModePicker finderLiveDarkModePicker = ydVar.f113692i;
            if (finderLiveDarkModePicker == null) {
                kotlin.jvm.internal.o.o("picker");
                throw null;
            }
            lVar.invoke(Integer.valueOf(finderLiveDarkModePicker.getValue() + 1));
        }
        ydVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansAnnouncementLevelSettingPanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
