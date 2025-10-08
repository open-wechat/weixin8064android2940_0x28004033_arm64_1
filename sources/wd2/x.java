package wd2;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391137d;

    public x(x3 x3Var) {
        this.f391137d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$checkAndChange2HalfScreenMode$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textViewN3 = this.f391137d.N3();
        if (textViewN3 != null) {
            textViewN3.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$checkAndChange2HalfScreenMode$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
