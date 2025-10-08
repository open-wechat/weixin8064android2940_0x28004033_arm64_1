package tw4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f367590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f3 f367591e;

    public c3(f3 f3Var, d3 d3Var) {
        this.f367591e = f3Var;
        this.f367590d = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMHalfBottomEditDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f3 f3Var = this.f367591e;
        String strTrim = (f3Var.M.getText() == null || f3Var.M.getText().toString() == null) ? "" : f3Var.M.getText().toString().trim();
        d3 d3Var = this.f367590d;
        if (d3Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
            d3Var.a(strTrim);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMHalfBottomEditDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
