package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.fd;
import x52.nl;

/* loaded from: classes3.dex */
public final class c2 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ i2 f318042d;

    /* renamed from: e */
    public final /* synthetic */ b2 f318043e;

    /* renamed from: f */
    public final /* synthetic */ fd f318044f;

    /* renamed from: g */
    public final /* synthetic */ int f318045g;

    public c2(i2 i2Var, b2 b2Var, fd fdVar, int i16) {
        this.f318042d = i2Var;
        this.f318043e = b2Var;
        this.f318044f = fdVar;
        this.f318045g = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$1$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        i2 i2Var = this.f318042d;
        oh5.l lVar = i2Var.f318261q;
        boolean z16 = false;
        if (lVar != null) {
            nl nlVar = nl.f420402a;
            int iIntValue = ((Number) nl.f420417b6.p()).intValue();
            b2 b2Var = this.f318043e;
            fd fdVar = this.f318044f;
            int i16 = this.f318045g;
            if (iIntValue == 1) {
                if (ah0.v.q(b2Var.f318003f).contains(((Number) lVar.f319907d).intValue(), ((Number) lVar.f319908e).intValue())) {
                    com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "onSingleTapConfirmed: topComment,content:" + fdVar.j() + ",position:" + i16, null);
                    di5.q qVar = i2Var.f318258n;
                    if (qVar != null) {
                        View itemView = b2Var.itemView;
                        kotlin.jvm.internal.o.f(itemView, "itemView");
                        qVar.invoke(fdVar, itemView, b2Var);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "OnLongClickListener-result = " + z16, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "onSingleTapConfirmed: topComment,content:" + fdVar.j() + ",position:" + i16, null);
                di5.q qVar2 = i2Var.f318258n;
                if (qVar2 != null) {
                    View itemView2 = b2Var.itemView;
                    kotlin.jvm.internal.o.f(itemView2, "itemView");
                    qVar2.invoke(fdVar, itemView2, b2Var);
                }
            }
            z16 = true;
            com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "OnLongClickListener-result = " + z16, null);
        }
        i2Var.f318262r = z16;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$1$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return z16;
    }
}
