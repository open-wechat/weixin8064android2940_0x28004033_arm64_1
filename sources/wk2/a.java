package wk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import wq4.f14;
import wq4.la0;
import wq4.pr0;
import wq4.qm;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qm f392772d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f392773e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pr0 f392774f;

    public a(qm qmVar, p pVar, pr0 pr0Var) {
        this.f392772d = qmVar;
        this.f392773e = pVar;
        this.f392774f = pr0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qm qmVar = this.f392772d;
        la0 la0Var = (la0) qmVar.getCustom(6);
        if (la0Var != null) {
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pa paVar = (pa) mVarC;
            p pVar = this.f392773e;
            Context context = pVar.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f14 f14Var = new f14();
            f14Var.set(1, (FinderJumpInfo) la0Var.getCustom(8));
            pa.Mf(paVar, context, f14Var, null, null, 8, null);
            long j16 = qmVar.getLong(0);
            String string = qmVar.getString(2);
            if (string == null) {
                string = "";
            }
            pVar.q(this.f392774f, j16, string);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
