package mu1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f307074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f307075e;

    public u(v vVar, n0 n0Var) {
        this.f307074d = vVar;
        this.f307075e = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f307074d;
        p0 p0Var = vVar.f307082n;
        if (p0Var != null) {
            p0Var.a(vVar, vVar.getAdapterPosition(), this.f307075e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
