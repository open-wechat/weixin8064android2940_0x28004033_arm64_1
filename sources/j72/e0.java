package j72;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;
import tw4.u7;
import wq4.wa4;
import wq4.ws1;
import y62.fl;

/* loaded from: classes3.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ws1 f278154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f278156f;

    public e0(ws1 ws1Var, v0 v0Var, View view) {
        this.f278154d = ws1Var;
        this.f278155e = v0Var;
        this.f278156f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f278342a;
        ws1 ws1Var = this.f278154d;
        String str2 = ws1Var.f413671d;
        String str3 = "";
        tVar.e(str2 == null ? "" : str2, 2, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        v0 v0Var = this.f278155e;
        v0Var.f278367b.N3();
        if (((zd2.v0) v0Var.f278367b.business(zd2.v0.class)).f444232v && ((zd2.v0) v0Var.f278367b.business(zd2.v0.class)).f444226u) {
            wa4 wa4Var = ws1Var.f413675h;
            if (wa4Var != null && (str = wa4Var.f413238d) != null) {
                str3 = str;
            }
            fl flVar = v0Var.f278367b;
            aj0.b bVar = aj0.b.P2;
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_AUTO_INPUT_MSG", str3);
            flVar.L3(bVar, bundle);
            m2.j(v0Var.f278368c, "[input-auto-wording] text = ".concat(str3), null);
        } else {
            u7.m(this.f278156f.getContext(), v0Var.f278366a.getContext().getResources().getString(R.string.d_h));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget$refreshBtnStatus$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
