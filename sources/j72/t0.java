package j72;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ta4;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f278343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ta4 f278344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ws1 f278345f;

    public t0(v0 v0Var, ta4 ta4Var, ws1 ws1Var) {
        this.f278343d = v0Var;
        this.f278344e = ta4Var;
        this.f278345f = ws1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v0.c(this.f278343d, this.f278344e);
        t tVar = t.f278342a;
        String str = this.f278345f.f413671d;
        if (str == null) {
            str = "";
        }
        tVar.e(str, 29, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
