package od2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.kx1;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t0 f318065d;

    /* renamed from: e */
    public final /* synthetic */ kx1 f318066e;

    /* renamed from: f */
    public final /* synthetic */ Context f318067f;

    public d0(t0 t0Var, kx1 kx1Var, Context context) {
        this.f318065d = t0Var;
        this.f318066e = kx1Var;
        this.f318067f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        t0 t0Var = this.f318065d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(t0Var.f318559e, "pushBtn-1, fastClick return", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = t0Var.f318559e;
        StringBuilder sb6 = new StringBuilder("pushBtn-1, presenter is null:");
        sb6.append(t0Var.f318566o == null);
        sb6.append(", promoteItem:");
        kx1 kx1Var = this.f318066e;
        sb6.append(ah0.b0.g(kx1Var));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        yk2.a aVar = t0Var.f318566o;
        if (aVar != null) {
            Context context = this.f318067f;
            kotlin.jvm.internal.o.f(context, "$context");
            aVar.z(context, kx1Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
