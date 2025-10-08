package j74;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f278439d;

    public a(e eVar) {
        this.f278439d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/base/view/FinderBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f278439d;
        eVar.b();
        eVar.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/ting/base/view/FinderBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
