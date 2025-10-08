package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class g00 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f111849d;

    public g00(CheckBox checkBox) {
        this.f111849d = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$Companion$jumpGame$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.sd((yc2.p0) mVarC, 28, 0, null, null, 14, null);
        this.f111849d.setChecked(!r9.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$Companion$jumpGame$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
