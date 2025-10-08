package hp1;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ CollectCreateQRCodeNewUI f263954d;

    public i0(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        this.f263954d = collectCreateQRCodeNewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/CollectCreateQRCodeNewUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f263954d.handleKeyboardTouchEvent(motionEvent);
        ie0.a.i(false, this, "com/tencent/mm/plugin/collect/ui/CollectCreateQRCodeNewUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
