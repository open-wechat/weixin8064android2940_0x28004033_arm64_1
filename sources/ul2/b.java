package ul2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import nt0.kc;
import org.json.JSONObject;
import tw4.u7;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f373985d;

    public b(n nVar) {
        this.f373985d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f373985d;
        m2.j(nVar.f374001e, "doUninterest", null);
        int i16 = nVar.f374006j;
        u uVar = nVar.f374000d;
        String str = uVar.f374024c;
        m2.j(str, "reportFeedback", null);
        if (i16 >= 0) {
            List list = uVar.f374030i;
            if (i16 < list.size()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", list.get(i16));
                    jSONObject.put("expTime", uVar.f374027f);
                    jSONObject.put("isClickAd", uVar.f374025d ? 1 : 0);
                    jSONObject.put("clickAdTimeMs", uVar.f374026e);
                    jSONObject.put("feedbackTimeMs", kc.c());
                    uVar.f374032k.put(jSONObject);
                } catch (Throwable th6) {
                    m2.n(str, th6, "reportFeedback", new Object[0]);
                }
            }
        }
        Context context = nVar.f373997a;
        u7.h(context, context.getResources().getString(R.string.d2g));
        nVar.c();
        di5.a aVar = nVar.f374008l;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
