package wk2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import pp2.k9;
import wq4.al2;
import wq4.pr0;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f392893d;

    /* renamed from: e */
    public final /* synthetic */ qd2.i0 f392894e;

    public h(p pVar, qd2.i0 i0Var) {
        this.f392893d = pVar;
        this.f392894e = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bindPromoteBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f392893d;
        pVar.getClass();
        qd2.i0 i0Var = this.f392894e;
        pr0 pr0Var = i0Var.f335592v;
        int i16 = pr0Var.getInteger(14) == 1 ? 2 : 1;
        Context context = pVar.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        tb2.e eVar = pVar.f393013e;
        long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
        long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
        Context context2 = pVar.itemView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        new rb2.r1(j16, j17, np2.c.e(context2), pr0Var.getLong(0), 3, 0L, i16, 0, al2VarJ3, 3, new o(pr0Var, i16, pVar, i0Var)).j();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder$bindPromoteBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
