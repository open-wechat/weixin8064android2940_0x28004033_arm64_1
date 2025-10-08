package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f318638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f5 f318639e;

    public v5(f6 f6Var, f5 f5Var) {
        this.f318638d = f6Var;
        this.f318639e = f5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$bindMember$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f318638d.D;
        if (lVar != null) {
            lVar.invoke(this.f318639e.f318127a);
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433986e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$bindMember$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
