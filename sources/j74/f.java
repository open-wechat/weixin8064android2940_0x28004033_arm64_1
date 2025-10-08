package j74;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.ting.base.view.TingBaseHalfDialog;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class f implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ TingBaseHalfDialog f278459d;

    public f(TingBaseHalfDialog tingBaseHalfDialog) {
        this.f278459d = tingBaseHalfDialog;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/base/view/TingBaseHalfDialog$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int i16 = TingBaseHalfDialog.f164669r;
        this.f278459d.cancel();
        ie0.a.i(true, this, "com/tencent/mm/plugin/ting/base/view/TingBaseHalfDialog$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
