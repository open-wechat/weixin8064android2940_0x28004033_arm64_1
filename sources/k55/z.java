package k55;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class z implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286526d;

    public z(k0 k0Var) {
        this.f286526d = k0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        k0 k0Var = this.f286526d;
        View.OnLongClickListener onLongClickListener = k0Var.f286479o;
        boolean zOnLongClick = onLongClickListener != null ? onLongClickListener.onLongClick(view) : false;
        if (k0Var.f286490z) {
            kk.c("SelectableEditTextHelper", "onLongClick:" + k0Var.C, new Object[0]);
            k0Var.getClass();
            String BRAND = Build.BRAND;
            if (!TextUtils.isEmpty(BRAND)) {
                kotlin.jvm.internal.o.f(BRAND, "BRAND");
                String lowerCase = BRAND.toLowerCase();
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                kotlin.jvm.internal.o.b("vivo", lowerCase);
            }
            if (k0Var.C) {
                ie0.a.i(false, this, "com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                return false;
            }
            zOnLongClick = true;
            k0Var.D = true;
            k0Var.q(k0Var.E, k0Var.F, true);
        }
        ie0.a.i(zOnLongClick, this, "com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zOnLongClick;
    }
}
