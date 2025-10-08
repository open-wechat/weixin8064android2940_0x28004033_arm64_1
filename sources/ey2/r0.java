package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import java.util.ArrayList;
import wq4.jn3;

/* loaded from: classes4.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jn3 f224575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HoneyPayMainUI f224576e;

    public r0(HoneyPayMainUI honeyPayMainUI, jn3 jn3Var) {
        this.f224576e = honeyPayMainUI;
        this.f224575d = jn3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/honey_pay/ui/HoneyPayMainUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jn3 jn3Var = this.f224575d;
        String str = jn3Var.f402571i;
        String str2 = jn3Var.f402572m;
        int i16 = HoneyPayMainUI.f133866v;
        this.f224576e.N6(str, false, str2);
        ie0.a.h(this, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayMainUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
