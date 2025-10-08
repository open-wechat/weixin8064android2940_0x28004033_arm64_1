package mu1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f307040d;

    public l(m mVar) {
        this.f307040d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3BaseHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f307040d;
        o0 o0Var = mVar.f307043d;
        if (o0Var != null) {
            o0Var.b(mVar, mVar.getAdapterPosition(), mVar.f307044e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3BaseHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
