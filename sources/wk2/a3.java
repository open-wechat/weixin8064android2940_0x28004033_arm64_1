package wk2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a3 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f392780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392781e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f392782f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f392783g;

    public a3(b4 b4Var, qd2.m0 m0Var, tb2.e eVar, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f392780d = b4Var;
        this.f392781e = m0Var;
        this.f392782f = eVar;
        this.f392783g = iVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpCartBtn$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag(R.id.ohu);
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.FloatArray");
        float[] fArr = (float[]) tag;
        b4 b4Var = this.f392780d;
        o55.r rVar = new o55.r(b4Var.itemView.getContext());
        int i16 = (int) fArr[0];
        int i17 = (int) fArr[1];
        View view2 = b4Var.itemView;
        y2 y2Var = new y2(b4Var);
        tb2.e eVar = this.f392782f;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f392783g;
        qd2.m0 m0Var = this.f392781e;
        rVar.h(view2, y2Var, new z2(m0Var, b4Var, eVar, iVar), i16, i17);
        b4.o(b4Var, m0Var);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpCartBtn$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
