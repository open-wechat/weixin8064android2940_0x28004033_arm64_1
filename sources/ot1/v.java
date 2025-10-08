package ot1;

import android.view.View;
import java.util.ArrayList;
import mu1.n0;
import mu1.p0;

/* loaded from: classes10.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f322304d;

    /* renamed from: e */
    public final /* synthetic */ n0 f322305e;

    public v(x xVar, n0 n0Var) {
        this.f322304d = xVar;
        this.f322305e = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f322304d;
        p0 p0Var = xVar.f322310h;
        if (p0Var != null) {
            p0Var.a(xVar, xVar.getAdapterPosition(), this.f322305e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
