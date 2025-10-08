package j72;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ta4;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ws1 f278210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f278212f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ta4 f278213g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f278214h;

    public h0(ws1 ws1Var, v0 v0Var, boolean z16, ta4 ta4Var, View view) {
        this.f278210d = ws1Var;
        this.f278211e = v0Var;
        this.f278212f = z16;
        this.f278213g = ta4Var;
        this.f278214h = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f278342a;
        String str = this.f278210d.f413671d;
        if (str == null) {
            str = "";
        }
        tVar.e(str, 27, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        v0 v0Var = this.f278211e;
        kotlinx.coroutines.x0 x0Var = v0Var.f278367b.f430651r;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new g0(this.f278212f, v0Var, this.f278213g, this.f278210d, this.f278214h, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
