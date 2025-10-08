package ot1;

import android.view.View;
import java.util.ArrayList;
import mu1.n0;
import mu1.p0;

/* loaded from: classes10.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f322306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f322307e;

    public w(x xVar, n0 n0Var) {
        this.f322306d = xVar;
        this.f322307e = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder$onBind$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f322306d;
        p0 p0Var = xVar.f322310h;
        if (p0Var != null) {
            p0Var.a(xVar, xVar.getAdapterPosition(), this.f322307e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder$onBind$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
