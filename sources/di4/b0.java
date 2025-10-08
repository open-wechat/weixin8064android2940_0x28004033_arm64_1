package di4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import mh4.d2;
import mh4.w0;

/* loaded from: classes9.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fi4.j f211742d;

    public b0(fi4.j jVar) {
        this.f211742d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachVerticalEntryViewItem$bindData$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ki4.e0 e0Var = (ki4.e0) this.f211742d;
        ki4.y yVar = e0Var.f290372b;
        yVar.f229610b.c(e0Var.a(hi4.d.f262003h));
        Integer num = e0Var.f290375e;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = e0Var.f290376f;
        yVar.f229610b.c(new hi4.a(iIntValue, 0, num2 != null ? num2.intValue() : 14, null, 0, yVar.f229609a, 0, 90, null));
        e0Var.getClass();
        d2 d2Var = new d2();
        Integer num3 = e0Var.f290376f;
        d2Var.f305076b = num3 != null ? num3.intValue() : 14;
        d2Var.f305080f = true;
        d2Var.A = !e0Var.f290379i;
        Integer num4 = e0Var.f290375e;
        d2Var.f305077c = num4 != null ? num4.intValue() : 0;
        d2Var.f305079e = e0Var.f290372b.f229609a;
        d2Var.f305093s = "57:::" + ((ki4.d0) e0Var.f290371a).f290366d;
        d2Var.f305075a = a3.f181960a;
        d2Var.f305082h = true;
        d2Var.f305083i = false;
        d2Var.f305095u = false;
        ((d1) ((w0) n0.c(w0.class))).Ba(d2Var);
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachVerticalEntryViewItem$bindData$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
