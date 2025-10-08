package qu1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f340213d;

    public n(o oVar) {
        this.f340213d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/widget/EmojiMineItemSimpleViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f340213d;
        p pVar = (p) oVar.f340201d;
        if (pVar != null) {
            oVar.f340214e.a(pVar, oVar.getAdapterPosition());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/widget/EmojiMineItemSimpleViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
