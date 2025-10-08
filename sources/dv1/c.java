package dv1;

import android.view.View;
import di5.p;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f216470d;

    /* renamed from: e */
    public final /* synthetic */ f f216471e;

    public c(d dVar, f fVar) {
        this.f216470d = dVar;
        this.f216471e = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/adapter/MoreStickerAdapter$StickerViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f216470d.getAdapterPosition();
        f fVar = this.f216471e;
        ou4.d dVar = (ou4.d) n0.Y(fVar.f216475d, adapterPosition);
        if (dVar != null && (pVar = fVar.f216477f) != null) {
            pVar.invoke(Integer.valueOf(adapterPosition), dVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/adapter/MoreStickerAdapter$StickerViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
