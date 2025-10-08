package mr0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f306314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qo0.a f306315e;

    public r(di5.l lVar, qo0.a aVar) {
        this.f306314d = lVar;
        this.f306315e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/utils/ViewExt$createEditItem$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f306314d.invoke(this.f306315e);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/utils/ViewExt$createEditItem$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
