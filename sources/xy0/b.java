package xy0;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ d f428304d;

    public b(d dVar) {
        this.f428304d = dVar;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/picker/view/BasePickerView$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (i16 == 4 && keyEvent.getAction() == 0) {
            d dVar = this.f428304d;
            if ((dVar.c() || dVar.f428308f.getParent() == null) ? false : true) {
                dVar.a();
                ie0.a.i(true, this, "com/tencent/mm/picker/view/BasePickerView$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return true;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/picker/view/BasePickerView$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
