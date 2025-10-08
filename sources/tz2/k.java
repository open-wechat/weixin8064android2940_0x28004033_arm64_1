package tz2;

import android.view.View;
import java.util.ArrayList;
import oz2.w4;

/* loaded from: classes10.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w4 f368274d;

    /* renamed from: e */
    public final /* synthetic */ int f368275e;

    /* renamed from: f */
    public final /* synthetic */ v f368276f;

    public k(v vVar, w4 w4Var, int i16) {
        this.f368276f = vVar;
        this.f368274d = w4Var;
        this.f368275e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/widget/LabelAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f368276f.A.b(this.f368274d, this.f368275e);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/widget/LabelAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
