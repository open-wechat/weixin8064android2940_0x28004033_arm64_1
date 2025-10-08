package cl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.repairer.ui.RepairerNewXmlUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import nt0.cc;
import tw4.u7;
import wq4.oh5;

/* loaded from: classes6.dex */
public final class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerNewXmlUI f24891d;

    public m3(RepairerNewXmlUI repairerNewXmlUI) {
        this.f24891d = repairerNewXmlUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerNewXmlUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wq4.b4 b4Var = new wq4.b4();
        b4Var.f395286g = 10002;
        RepairerNewXmlUI repairerNewXmlUI = this.f24891d;
        String string = ((MMEditText) repairerNewXmlUI.findViewById(R.id.psp)).getText().toString();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = string;
        oh5Var.f406578e = true;
        b4Var.f395287h = oh5Var;
        String string2 = ((MMEditText) repairerNewXmlUI.findViewById(R.id.pwk)).getText().toString();
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = string2;
        oh5Var2.f406578e = true;
        b4Var.f395284e = oh5Var2;
        com.tencent.mm.modelbase.p0 p0Var = new com.tencent.mm.modelbase.p0(b4Var, false, false, false);
        ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).getClass();
        cc.f314154a.v5(p0Var);
        String str = RepairerNewXmlUI.e;
        kotlin.jvm.internal.o.g(string, "<set-?>");
        RepairerNewXmlUI.e = string;
        kotlin.jvm.internal.o.g(string2, "<set-?>");
        RepairerNewXmlUI.f = string2;
        u7.n(repairerNewXmlUI.getContext(), "\u63a8\u9001\u6210\u529f\uff01");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerNewXmlUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
