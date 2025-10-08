package cl3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final s3 f24951d = new s3();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.feature.wxpay.j) ((gc0.m) bv4.n0.c(gc0.m.class))).aa();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
