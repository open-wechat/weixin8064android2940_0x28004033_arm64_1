package e72;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import ph5.n0;

/* loaded from: classes.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f219534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f219535e;

    public e(Context context, g gVar) {
        this.f219534d = context;
        this.f219535e = gVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f219535e.f219538J.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        a holder = (a) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        g gVar = this.f219535e;
        o oVar = (o) n0.Y(gVar.f219538J, i16);
        View view = holder.f219509d;
        if (oVar != null) {
            l lVar = oVar instanceof l ? (l) oVar : null;
            if (lVar != null) {
                holder.f219510e.setImageDrawable(gk.e(view.getContext(), ((Number) lVar.d().f319907d).intValue(), ((Number) ((oh5.n) gVar.K).getValue()).intValue()));
                holder.f219511f.setText(view.getContext().getString(((Number) lVar.d().f319908e).intValue()));
            }
        }
        if (oVar != null) {
            m mVar = oVar instanceof m ? (m) oVar : null;
            if (mVar != null) {
                view.setOnClickListener(new c(mVar, i16, gVar));
            }
        }
        if (oVar != null) {
            n nVar = oVar instanceof n ? (n) oVar : null;
            if (nVar != null) {
                view.setOnTouchListener(new d(nVar));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(this.f219534d).inflate(R.layout.dr9, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
