package hw3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;

/* loaded from: classes4.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f265484d;

    public j(k kVar) {
        this.f265484d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f265484d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$3$1");
        try {
            p pVar = kVar.f265489h;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
            r3 r3Var = pVar.f265501b;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
            if (r3Var == null) {
                Context context = kVar.f265488g;
                if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                    p pVar2 = kVar.f265489h;
                    r3 r3VarP = e1.P(kVar.f265488g, "", "\u52a0\u8f7d\u4e2d", true, true, null);
                    SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                    pVar2.f265501b = r3VarP;
                    SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                }
            }
        } catch (Throwable th6) {
            m2.e("HalfSubscribeController", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$3$1");
    }
}
