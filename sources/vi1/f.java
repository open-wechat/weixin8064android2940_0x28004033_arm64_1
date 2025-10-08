package vi1;

import android.view.View;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import java.util.ArrayList;
import wq4.ux;
import wq4.wx;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ux f382150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wx f382152f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wi1.b f382153g;

    public f(ux uxVar, BizComSchIntermediateUI bizComSchIntermediateUI, wx wxVar, wi1.b bVar) {
        this.f382150d = uxVar;
        this.f382151e = bizComSchIntermediateUI;
        this.f382152f = wxVar;
        this.f382153g = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI$initBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f382150d.f412050d;
        b[] bVarArr = b.f382128d;
        BizComSchIntermediateUI bizComSchIntermediateUI = this.f382151e;
        if (i16 == 2) {
            BizComSchIntermediateUI.K6(bizComSchIntermediateUI, this.f382152f, this.f382153g);
        } else {
            b[] bVarArr2 = b.f382128d;
            if (i16 == 1) {
                int i17 = BizComSchIntermediateUI.f88453w;
                bizComSchIntermediateUI.R6();
            } else {
                bizComSchIntermediateUI.Q6();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/biz/scheme/BizComSchIntermediateUI$initBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
