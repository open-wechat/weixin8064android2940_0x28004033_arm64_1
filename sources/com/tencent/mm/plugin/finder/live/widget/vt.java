package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vt implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f113470d;

    public vt(CheckBox checkBox) {
        this.f113470d = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckBox checkBox = this.f113470d;
        checkBox.setChecked(!checkBox.isChecked());
        com.tencent.mm.plugin.finder.assist.r3.f97037a.a(yc2.q1.f434279c3, Integer.valueOf(checkBox.isChecked() ? 1 : 0));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
