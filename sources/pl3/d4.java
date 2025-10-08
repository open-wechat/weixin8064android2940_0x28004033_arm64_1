package pl3;

import android.app.Activity;
import android.view.View;
import com.tencent.mars.cdn.CdnLogic;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ aw0.t2 f328181d;

    /* renamed from: e */
    public final /* synthetic */ j4 f328182e;

    public d4(aw0.t2 t2Var, j4 j4Var) {
        this.f328181d = t2Var;
        this.f328182e = j4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerVideoMsgDebugUIC$refreshUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ao4.d dVar = new ao4.d();
        aw0.t2 t2Var = this.f328181d;
        String strG = t2Var.g();
        kotlin.jvm.internal.o.f(strG, "getRecvXml(...)");
        dVar.fromXml(strG);
        ao4.c cVarM = dVar.m();
        cVarM.set(cVarM.f8312d + 24, CdnLogic.createAeskey());
        t2Var.f9986w = dVar.toXml();
        t2Var.U = 2097152;
        j4 j4Var = this.f328182e;
        ((aw0.u2) j4Var.M3()).A(t2Var);
        Activity context = j4Var.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = "\u539f\u89c6\u9891aeskey\u5df2\u4fee\u6539\uff0c\u4e0b\u8f7d\u539f\u89c6\u9891\u5c06\u5931\u8d25(-21014)";
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerVideoMsgDebugUIC$refreshUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
