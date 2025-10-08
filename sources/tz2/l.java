package tz2;

import android.view.View;
import java.util.ArrayList;
import oz2.w4;

/* loaded from: classes10.dex */
public class l implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ w4 f368277d;

    /* renamed from: e */
    public final /* synthetic */ int f368278e;

    /* renamed from: f */
    public final /* synthetic */ v f368279f;

    public l(v vVar, w4 w4Var, int i16) {
        this.f368279f = vVar;
        this.f368277d = w4Var;
        this.f368278e = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/widget/LabelAdapter$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        this.f368279f.A.T(this.f368277d.f323465f, this.f368278e);
        ie0.a.i(true, this, "com/tencent/mm/plugin/label/ui/widget/LabelAdapter$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
