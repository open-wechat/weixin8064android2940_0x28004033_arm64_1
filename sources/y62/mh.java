package y62;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class mh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ th f431267d;

    public mh(th thVar) {
        this.f431267d = thVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditText editText = this.f431267d.B;
        if (editText != null) {
            editText.setText("");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
