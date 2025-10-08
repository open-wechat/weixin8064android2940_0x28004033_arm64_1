package mu1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f307070d;

    /* renamed from: e */
    public final /* synthetic */ n0 f307071e;

    public t(v vVar, n0 n0Var) {
        this.f307070d = vVar;
        this.f307071e = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f307070d;
        p0 p0Var = vVar.f307082n;
        if (p0Var != null) {
            p0Var.a(vVar, vVar.getAdapterPosition(), this.f307071e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
