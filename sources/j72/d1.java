package j72;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.hb4;

/* loaded from: classes3.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hb4 f278144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f278145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o1 f278146f;

    public d1(hb4 hb4Var, w0 w0Var, o1 o1Var) {
        this.f278144d = hb4Var;
        this.f278145e = w0Var;
        this.f278146f = o1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f278342a;
        hb4 hb4Var = this.f278144d;
        tVar.e((hb4Var == null || (str2 = hb4Var.f400713m) == null) ? "" : str2, 23, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : (hb4Var == null || (str = hb4Var.f400711h) == null) ? "" : str, (28 & 16) != 0 ? null : null);
        w0 w0Var = this.f278145e;
        kotlinx.coroutines.x0 x0Var = w0Var.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new c1(this.f278146f, hb4Var, w0Var, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
