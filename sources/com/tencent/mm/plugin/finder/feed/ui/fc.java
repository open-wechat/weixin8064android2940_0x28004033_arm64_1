package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveRemindConsumeWecoinUI f104259d;

    /* renamed from: e */
    public final /* synthetic */ int f104260e;

    public fc(FinderLiveRemindConsumeWecoinUI finderLiveRemindConsumeWecoinUI, int i16) {
        this.f104259d = finderLiveRemindConsumeWecoinUI;
        this.f104260e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveRemindConsumeWecoinUI$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveRemindConsumeWecoinUI finderLiveRemindConsumeWecoinUI = this.f104259d;
        int i16 = 0;
        for (Object obj : finderLiveRemindConsumeWecoinUI.f103622s) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            ((hc) obj).f104361b = i16 == this.f104260e;
            i16 = i17;
        }
        finderLiveRemindConsumeWecoinUI.f103623t.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveRemindConsumeWecoinUI$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
