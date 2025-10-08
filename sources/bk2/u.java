package bk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f16789d;

    public u(v vVar) {
        this.f16789d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplayLivingHeaderPlugin$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f16789d.R0().finish();
        xj2.u0 u0Var = xj2.k1.f424159r;
        zd2.v0 v0Var = (zd2.v0) u0Var.a().e(zd2.v0.class);
        if (v0Var != null) {
            v0Var.E1 = false;
        }
        u0Var.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayLivingHeaderPlugin$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
