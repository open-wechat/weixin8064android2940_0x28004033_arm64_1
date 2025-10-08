package wv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.tsm.TSMException;
import java.util.ArrayList;
import java.util.Collections;
import nr3.u5;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f417619d;

    public i(j jVar) {
        this.f417619d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$3$1");
        m2.j("GLCardAnimView", "startFlip", null);
        GLCardAnimView gLCardAnimView = this.f417619d.f417620e;
        int i16 = GLCardAnimView.A;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        gLCardAnimView.getClass();
        SnsMethodCalculate.markStartTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        StringBuilder sb6 = new StringBuilder("startFlip, target=null?");
        sb6.append(gLCardAnimView.f154028v == null);
        sb6.append(", mainView=null?");
        sb6.append(gLCardAnimView.f154029w == null);
        m2.j("GLCardAnimView", sb6.toString(), null);
        View view = gLCardAnimView.f154028v;
        if (view != null && gLCardAnimView.f154029w != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/shakead/GLCardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/widget/shakead/GLCardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view2 = gLCardAnimView.f154028v;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/shakead/GLCardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/widget/shakead/GLCardAnimView", "startFlip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            u5 u5Var = new u5(gLCardAnimView.f154028v, gLCardAnimView.f154029w, gLCardAnimView.f154024r, false, 1000, TSMException.ERR_JNIV2_BEGIN);
            k kVar = new k(gLCardAnimView);
            SnsMethodCalculate.markStartTimeMs("setOnFlipListener", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
            u5Var.f313881h = kVar;
            SnsMethodCalculate.markEndTimeMs("setOnFlipListener", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper");
            u5Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("startFlip", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$3$1");
    }
}
