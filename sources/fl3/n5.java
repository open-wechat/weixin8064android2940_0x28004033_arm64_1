package fl3;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f231442d;

    public n5(EditText editText) {
        this.f231442d = editText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerSetTextStatusDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Editable text = this.f231442d.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        m5 m5Var = m5.f231431a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "trydownload imgback start:".concat(string), null);
        ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(string, m5Var);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerSetTextStatusDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
