package vi2;

import android.view.View;
import java.util.ArrayList;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f382378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vr2 f382379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f382380f;

    public s4(t4 t4Var, vr2 vr2Var, int i16) {
        this.f382378d = t4Var;
        this.f382379e = vr2Var;
        this.f382380f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostTopicUIC$RvAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f382378d.f382390e.invoke(this.f382379e.getString(0), Integer.valueOf(this.f382380f + 1));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostTopicUIC$RvAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
