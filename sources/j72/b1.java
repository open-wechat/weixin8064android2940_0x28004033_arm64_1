package j72;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.hb4;

/* loaded from: classes3.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hb4 f278113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f278114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f278115f;

    public b1(hb4 hb4Var, o1 o1Var, w0 w0Var) {
        this.f278113d = hb4Var;
        this.f278114e = o1Var;
        this.f278115f = w0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f278342a;
        hb4 hb4Var = this.f278113d;
        if (hb4Var == null || (str = hb4Var.f400713m) == null) {
            str = "";
        }
        tVar.e(str, 25, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        o1 o1Var = this.f278114e;
        m2.j(o1Var.f278290c, "lotteryBtn clicked", null);
        if (!o1.a(o1Var)) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        kotlinx.coroutines.x0 x0Var = this.f278115f.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new a1(o1Var, hb4Var, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
