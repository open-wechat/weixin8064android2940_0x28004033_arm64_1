package p35;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f324104d;

    public c(h hVar) {
        this.f324104d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/screenshot/MMImageBottomSheet$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f324104d;
        if (hVar.f324117l2) {
            hVar.v();
        } else {
            hVar.x();
        }
        ie0.a.h(this, "com/tencent/mm/ui/screenshot/MMImageBottomSheet$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
