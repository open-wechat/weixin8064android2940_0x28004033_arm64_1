package az0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f10423d;

    public q(r rVar) {
        this.f10423d = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/player/component/LivePhotoTagViewPc$buildView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f10423d;
        rVar.f("onClick tag to play");
        ((p) rVar.a(p.class)).i();
        ie0.a.h(this, "com/tencent/mm/player/component/LivePhotoTagViewPc$buildView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
