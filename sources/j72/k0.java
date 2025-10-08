package j72;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ws1 f278237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278238e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f278239f;

    public k0(ws1 ws1Var, v0 v0Var, View view) {
        this.f278237d = ws1Var;
        this.f278238e = v0Var;
        this.f278239f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f278342a;
        ws1 ws1Var = this.f278237d;
        String str = ws1Var.f413671d;
        if (str == null) {
            str = "";
        }
        tVar.e(str, 2, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        v0 v0Var = this.f278238e;
        kotlinx.coroutines.x0 x0Var = v0Var.f278367b.f430651r;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new j0(v0Var, ws1Var, this.f278239f, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
