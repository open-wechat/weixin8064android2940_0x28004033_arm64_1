package az0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class u implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f10439d;

    public u(w wVar) {
        this.f10439d = wVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/player/component/LivePhotoThumbViewPc$buildView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        w wVar = this.f10439d;
        if (!((p) wVar.a(p.class)).k()) {
            ((p) wVar.a(p.class)).i();
            wVar.f10446k = true;
        }
        ie0.a.i(true, this, "com/tencent/mm/player/component/LivePhotoThumbViewPc$buildView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
