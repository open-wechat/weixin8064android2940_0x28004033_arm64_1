package ps2;

import android.view.View;
import java.util.ArrayList;
import wq4.gk0;
import wq4.x46;

/* loaded from: classes9.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ns2.g f330506d;

    /* renamed from: e */
    public final /* synthetic */ gk0 f330507e;

    public a0(ns2.g gVar, gk0 gk0Var) {
        this.f330506d = gVar;
        this.f330507e = gk0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC$switchArrowUp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x46 x46Var = this.f330507e.f399997d;
        this.f330506d.V3(String.valueOf(x46Var != null ? x46Var.f414009d : null));
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC$switchArrowUp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
