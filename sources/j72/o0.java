package j72;

import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.e15;
import wq4.jb4;
import yc2.u3;

/* loaded from: classes3.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb4 f278286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278287e;

    public o0(jb4 jb4Var, v0 v0Var) {
        this.f278286d = jb4Var;
        this.f278287e = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, IOException {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f278342a;
        u3 u3Var = u3.f434607e;
        jb4 jb4Var = this.f278286d;
        e15 e15Var = jb4Var.f402247h;
        String str3 = "";
        if (e15Var == null || (str = e15Var.f397838e) == null) {
            str = "";
        }
        if (e15Var != null && (str2 = e15Var.f397837d) != null) {
            str3 = str2;
        }
        tVar.g(1024, str, str3);
        v0.d(this.f278287e, jb4Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshLotteryContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
