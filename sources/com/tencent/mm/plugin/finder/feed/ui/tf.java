package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class tf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiAddGuideUI f104756d;

    public tf(FinderPoiAddGuideUI finderPoiAddGuideUI) {
        this.f104756d = finderPoiAddGuideUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderPoiAddGuideUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPoiAddGuideUI finderPoiAddGuideUI = this.f104756d;
        CheckBox checkBox = finderPoiAddGuideUI.f103704q;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        checkBox.setChecked(!checkBox.isChecked());
        CheckBox checkBox2 = finderPoiAddGuideUI.f103704q;
        if (checkBox2 == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        finderPoiAddGuideUI.f103709v = checkBox2.isChecked();
        if (finderPoiAddGuideUI.f103709v) {
            Button button = finderPoiAddGuideUI.f103706s;
            if (button == null) {
                kotlin.jvm.internal.o.o("addButton");
                throw null;
            }
            button.setBackgroundResource(R.drawable.jk);
            Button button2 = finderPoiAddGuideUI.f103706s;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("addButton");
                throw null;
            }
            button2.setTextColor(finderPoiAddGuideUI.getResources().getColor(android.R.color.white));
        } else {
            Button button3 = finderPoiAddGuideUI.f103706s;
            if (button3 == null) {
                kotlin.jvm.internal.o.o("addButton");
                throw null;
            }
            button3.setBackgroundResource(R.drawable.jr);
            Button button4 = finderPoiAddGuideUI.f103706s;
            if (button4 == null) {
                kotlin.jvm.internal.o.o("addButton");
                throw null;
            }
            button4.setTextColor(finderPoiAddGuideUI.getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderPoiAddGuideUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
