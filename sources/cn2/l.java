package cn2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f25461d;

    public l(t tVar) {
        this.f25461d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin$setupSettingView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f25461d.f25486n.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin$setupSettingView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
