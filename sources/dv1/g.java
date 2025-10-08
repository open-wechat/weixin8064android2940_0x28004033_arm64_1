package dv1;

import android.view.View;
import di5.p;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f216479d;

    /* renamed from: e */
    public final /* synthetic */ l f216480e;

    /* renamed from: f */
    public final /* synthetic */ View f216481f;

    public g(h hVar, l lVar, View view) {
        this.f216479d = hVar;
        this.f216480e = lVar;
        this.f216481f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/adapter/StickerAdapter$BaseViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f216479d.getAdapterPosition();
        l lVar = this.f216480e;
        ou4.d dVarV = lVar.v(adapterPosition);
        if (dVarV != null && (pVar = lVar.f216485e) != null) {
            pVar.invoke(Integer.valueOf(adapterPosition), dVarV);
        }
        this.f216481f.requestFocus();
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/adapter/StickerAdapter$BaseViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
