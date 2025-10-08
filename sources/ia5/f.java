package ia5;

import android.view.View;
import di5.l;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f269016d;

    /* renamed from: e */
    public final /* synthetic */ int f269017e;

    public f(h hVar, int i16) {
        this.f269016d = hVar;
        this.f269017e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wepicker/WePicker$WePickerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f269016d;
        l lVar = hVar.f269025n;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.f269017e - (hVar.f269019e / 2)));
        }
        ie0.a.h(this, "com/tencent/mm/wepicker/WePicker$WePickerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
