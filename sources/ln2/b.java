package ln2;

import android.view.View;
import di5.p;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes10.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f298835d;

    /* renamed from: e */
    public final /* synthetic */ f f298836e;

    public b(c cVar, f fVar) {
        this.f298835d = cVar;
        this.f298836e = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$BaseViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f298835d.getAdapterPosition();
        f fVar = this.f298836e;
        ou4.d dVar = (ou4.d) n0.Y(fVar.f298842d, adapterPosition);
        if (dVar != null && (pVar = fVar.f298846h) != null) {
            pVar.invoke(Integer.valueOf(adapterPosition), dVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$BaseViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
