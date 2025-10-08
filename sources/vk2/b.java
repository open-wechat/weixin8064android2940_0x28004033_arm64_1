package vk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import wq4.f14;
import wq4.la0;
import wq4.qm;

/* loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qm f383715d;

    /* renamed from: e */
    public final /* synthetic */ d f383716e;

    public b(qm qmVar, d dVar) {
        this.f383715d = qmVar;
        this.f383716e = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$BulkBuyEditViewHolder$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        la0 la0Var = (la0) this.f383715d.getCustom(6);
        if (la0Var != null) {
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = this.f383716e.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f14 f14Var = new f14();
            f14Var.set(1, (FinderJumpInfo) la0Var.getCustom(8));
            pa.Mf((pa) mVarC, context, f14Var, null, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$BulkBuyEditViewHolder$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
