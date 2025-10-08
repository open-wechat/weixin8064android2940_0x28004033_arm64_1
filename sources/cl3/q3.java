package cl3;

import android.view.View;
import com.tencent.kinda.framework.module.impl.KindaThirdPayService;
import com.tencent.kinda.gen.ITransmitKvData;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final q3 f24933d = new q3();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((cc.s) ((dc.o) bv4.n0.c(dc.o.class))).getClass();
        new KindaThirdPayService().startDcepPayImpl("1234", "dcep://uniwallet/unipay", ITransmitKvData.create(), new p3());
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
