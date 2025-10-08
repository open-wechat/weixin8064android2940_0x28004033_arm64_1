package e55;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f218900d;

    public v0(c1 c1Var) {
        this.f218900d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$fullScreenEdtLayout$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f218900d;
        c1Var.f218720b.j();
        InputMethodManager inputMethodManager = (InputMethodManager) ((oh5.n) c1Var.f218730l).getValue();
        m2.j("MicroMsg.FullScreenEditHelper", "fulledt container click called " + (inputMethodManager != null ? Boolean.valueOf(inputMethodManager.showSoftInput(c1Var.f218720b.view(), 0)) : null), null);
        ie0.a.h(this, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$fullScreenEdtLayout$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
