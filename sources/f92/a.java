package f92;

import android.view.View;
import java.util.ArrayList;
import r82.o2;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f227496d;

    /* renamed from: e */
    public final /* synthetic */ o0 f227497e;

    /* renamed from: f */
    public final /* synthetic */ m0 f227498f;

    public a(d dVar, o0 o0Var, m0 m0Var) {
        this.f227496d = dVar;
        this.f227497e = o0Var;
        this.f227498f = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/widget/KTVSingMicAnchorCoverWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f227496d;
        boolean zE = dVar.E();
        o0 o0Var = this.f227497e;
        if (zE || o0Var.V()) {
            n92.b bVarB = o0Var.b();
            if (bVarB != null) {
                ((o2) bVarB).o4(4);
            }
            g72.a aVar = (g72.a) this.f227498f.l(g72.a.class);
            if (aVar != null) {
                aVar.N3(2, 4);
            }
        } else {
            dVar.R();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/widget/KTVSingMicAnchorCoverWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
