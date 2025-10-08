package rc2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import md2.k4;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f344201d;

    public g0(i0 i0Var) {
        this.f344201d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAssistPromoteWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k4 k4Var = k4.f304092a;
        i0 i0Var = this.f344201d;
        Context context = i0Var.f344212d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (k4Var.Z1(context)) {
            com.tencent.mm.plugin.finder.live.plugin.i.o1(i0Var.f344214f, "PORTRAIT_ACTION_PROMOTE_CLICK", null, 2, null);
        } else {
            aj0.c.e(i0Var.f344213e, aj0.b.B2, null, 2, null);
        }
        w62.c.b(w62.c.f389175a, i0Var.f344214f.S0(), 2, 0, null, 0, 28, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAssistPromoteWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
