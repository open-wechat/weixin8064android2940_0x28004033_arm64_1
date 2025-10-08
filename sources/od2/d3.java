package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f318073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z2 f318075f;

    public d3(f3 f3Var, int i16, z2 z2Var) {
        this.f318073d = f3Var;
        this.f318074e = i16;
        this.f318075f = z2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveDelCommentManagerAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f3 f3Var = this.f318073d;
        ArrayList arrayList2 = f3Var.f318116e;
        int i16 = this.f318074e;
        boolean z16 = ((e3) arrayList2.get(i16)).f318101b;
        ((e3) f3Var.f318116e.get(i16)).f318101b = !z16;
        ((e3) f3Var.f318115d.get(i16)).f318101b = ((e3) f3Var.f318116e.get(i16)).f318101b;
        this.f318075f.f318749f.setChecked(!z16);
        di5.a aVar = f3Var.f318117f;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveDelCommentManagerAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
