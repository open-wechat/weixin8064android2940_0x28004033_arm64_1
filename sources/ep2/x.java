package ep2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f223007d;

    public x(a0 a0Var) {
        this.f223007d = a0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper$initView$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (vs4.c.a()) {
            a0 a0Var = this.f223007d;
            a0Var.getClass();
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198339w = "\u53d6\u6d88";
            aVar.f198338v = "\u786e\u8ba4";
            aVar.E = new z(a0Var);
            aVar.f198320d = "\u8bf7\u8f93\u5165\u8c03\u8bd5Webview url\uff01";
            g0 g0Var = new g0(a0Var.f222946j, R.style.wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar.f198329m;
            if (a0Var2 != null) {
                a0Var2.a(g0Var.f198412r);
            }
            g0Var.show();
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper$initView$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return z16;
    }
}
