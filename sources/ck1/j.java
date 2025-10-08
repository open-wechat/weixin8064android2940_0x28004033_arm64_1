package ck1;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI;
import com.tencent.mm.ui.tools.k7;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class j implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizSearchDetailPageUI f24484d;

    public j(BizSearchDetailPageUI bizSearchDetailPageUI) {
        this.f24484d = bizSearchDetailPageUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/BizSearchDetailPageUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        BizSearchDetailPageUI bizSearchDetailPageUI = this.f24484d;
        k7 k7Var = bizSearchDetailPageUI.f88538e;
        if (k7Var != null) {
            k7Var.a();
        }
        bizSearchDetailPageUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/brandservice/ui/BizSearchDetailPageUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
