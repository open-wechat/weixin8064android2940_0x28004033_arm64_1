package jg3;

import android.view.View;
import di5.q;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f279829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f279830e;

    public d(i iVar, int i16) {
        this.f279829d = iVar;
        this.f279830e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f279829d;
        q qVar = iVar.f279842e;
        if (qVar != null) {
            List list = iVar.f279841d;
            int i16 = this.f279830e;
            qVar.invoke(list.get(i16), Integer.valueOf(i16), -1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
