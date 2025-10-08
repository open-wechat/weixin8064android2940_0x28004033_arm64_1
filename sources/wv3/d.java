package wv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.tsm.TSMException;
import java.util.ArrayList;
import java.util.Collections;
import nr3.u5;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f417614d;

    public d(e eVar) {
        this.f417614d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$3$1");
        m2.j("ShakeCardAnimView", "startFlip", null);
        CardAnimView cardAnimView = this.f417614d.f417615e;
        int i16 = CardAnimView.f154014p;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        cardAnimView.getClass();
        SnsMethodCalculate.markStartTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        StringBuilder sb6 = new StringBuilder("startFlip, target=null?");
        sb6.append(cardAnimView.f154019h == null);
        sb6.append(", mainView=null?");
        sb6.append(cardAnimView.f154020i == null);
        m2.j("ShakeCardAnimView", sb6.toString(), null);
        View view = cardAnimView.f154019h;
        if (view != null && cardAnimView.f154020i != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view2 = cardAnimView.f154019h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            u5 u5Var = new u5(cardAnimView.f154019h, cardAnimView.f154020i, cardAnimView.f154015d, false, 1000, TSMException.ERR_JNIV2_BEGIN);
            f fVar = new f(cardAnimView);
            SnsMethodCalculate.markStartTimeMs("setOnFlipListener", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
            u5Var.f313881h = fVar;
            SnsMethodCalculate.markEndTimeMs("setOnFlipListener", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
            u5Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$3$1");
    }
}
