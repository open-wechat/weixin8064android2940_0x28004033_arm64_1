package k82;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import oe2.o1;
import oe2.p1;

/* loaded from: classes3.dex */
public final class u extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f287241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f287242e;

    public u(w wVar, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f287242e = wVar;
        this.f287241d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f287242e.f287252p).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        s holder = (s) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w wVar = this.f287242e;
        xd2.p pVar = (xd2.p) ((ArrayList) wVar.f287252p).get(i16);
        p1 p1Var = p1.f319052a;
        p1Var.a().c(new oe2.w(pVar.f422720b, null, 2, null), holder.f287234d, p1Var.h(o1.f319029h));
        holder.f287235e.setText(pVar.f422722d);
        xd2.p pVar2 = wVar.f287253q;
        holder.f287236f.setVisibility(kotlin.jvm.internal.o.b(pVar2 != null ? pVar2.f422721c : null, pVar.f422721c) ? 0 : 8);
        holder.itemView.setOnClickListener(new t(wVar, pVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f287241d).inflate(R.layout.div, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new s(this, viewInflate);
    }
}
