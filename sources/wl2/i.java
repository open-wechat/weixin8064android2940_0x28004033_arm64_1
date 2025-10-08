package wl2;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import nt0.kc;
import org.json.JSONObject;
import tw4.u7;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f393416d;

    public i(o oVar) {
        this.f393416d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f393416d;
        m2.j(oVar.f393426e, "click reason 1", null);
        q qVar = oVar.f393425d;
        String str = qVar.f393435c;
        m2.j(str, "reportFeedback", null);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", qVar.f393440h);
            jSONObject.put("expTime", qVar.f393438f);
            jSONObject.put("isClickAd", qVar.f393436d ? 1 : 0);
            jSONObject.put("clickAdTimeMs", qVar.f393437e);
            jSONObject.put("feedbackTimeMs", kc.c());
            qVar.f393441i.put(jSONObject);
        } catch (Throwable th6) {
            m2.n(str, th6, "reportFeedbackGood", new Object[0]);
        }
        Activity activity = oVar.f393422a;
        u7.h(activity, activity.getResources().getString(R.string.ck6));
        oVar.c();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
