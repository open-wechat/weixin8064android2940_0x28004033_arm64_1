package k55;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286525d;

    public y(k0 k0Var) {
        this.f286525d = k0Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        boolean z16 = false;
        kk.a("SelectableEditTextHelper", "init() called with: view = " + view + ", i = " + i16 + ", keyEvent = " + keyEvent, new Object[0]);
        k0 k0Var = this.f286525d;
        k0Var.getClass();
        if (k0Var.f286490z) {
            if (keyEvent != null && keyEvent.getAction() == 1) {
                z16 = true;
            }
            if (z16) {
                switch (i16) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        k0Var.a();
                        break;
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
