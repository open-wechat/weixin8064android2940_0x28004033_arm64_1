package j72;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ws1 f278182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278183e;

    public f0(ws1 ws1Var, v0 v0Var) {
        this.f278182d = ws1Var;
        this.f278183e = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f278342a;
        ws1 ws1Var = this.f278182d;
        String str = ws1Var.f413671d;
        if (str == null) {
            str = "";
        }
        tVar.e(str, 2, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        this.f278183e.f278367b.P3(ws1Var.f413671d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
