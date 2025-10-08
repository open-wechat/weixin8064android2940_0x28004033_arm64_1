package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class gr implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158654d;

    public gr(SnsTimeLineUI snsTimeLineUI) {
        this.f158654d = snsTimeLineUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$44");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$44", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        SnsTimeLineUI.g7(this.f158654d);
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$44", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$44");
        return true;
    }
}
