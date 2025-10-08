package pl3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l2 f328232d;

    public i2(l2 l2Var) {
        this.f328232d = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerHonorRiskDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rt4.c cVar = rt4.c.f349562a;
        Class cls = (Class) ((oh5.n) rt4.c.f349563b).getValue();
        if (cls != null) {
            try {
                Object objInvoke = cls.getMethod("getDeviceHealthDetectApiTag", new Class[0]).invoke(((oh5.n) rt4.c.f349564c).getValue(), new Object[0]);
                kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) objInvoke).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Honor..DeviceHealthDetect", "device health api tag is::" + iIntValue, null);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Honor..DeviceHealthDetect", th6, "old version of touch detect api ", new Object[0]);
                iIntValue = -2;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Honor..DeviceHealthDetect", "This device does not support DeviceHealthDetect", null);
            iIntValue = -1;
        }
        AppCompatActivity activity = this.f328232d.getActivity();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
        b4Var.f198353c = String.valueOf(iIntValue);
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerHonorRiskDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
