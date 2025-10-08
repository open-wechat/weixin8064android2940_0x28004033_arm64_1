package fl3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDBSelectDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerDBSelectDemoUI f231467d;

    public r0(RepairerDBSelectDemoUI repairerDBSelectDemoUI) {
        this.f231467d = repairerDBSelectDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte[] bytes;
        CharSequence text;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDBSelectDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerDBSelectDemoUI repairerDBSelectDemoUI = this.f231467d;
        repairerDBSelectDemoUI.getClass();
        String str = "db_exec_info_" + qp4.m1.d("yyyy-MM-dd_HH_mm_ss", System.currentTimeMillis() / 1000) + ".json";
        qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
        TextView textView = repairerDBSelectDemoUI.f;
        if (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
            bytes = null;
        } else {
            bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        }
        ((l80.h) b1Var).Fa(str, bytes, true);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDBSelectDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
