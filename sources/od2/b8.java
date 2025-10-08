package od2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import wq4.ar1;

/* loaded from: classes9.dex */
public final class b8 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f318027d;

    /* renamed from: e, reason: collision with root package name */
    public final zd2.f5 f318028e;

    /* renamed from: f, reason: collision with root package name */
    public String f318029f;

    /* renamed from: g, reason: collision with root package name */
    public final int f318030g;

    public b8(Context context, k72.r0 controller, kotlinx.coroutines.x0 x0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f318027d = new ArrayList();
        this.f318028e = (zd2.f5) controller.business(zd2.f5.class);
        this.f318029f = "";
        this.f318030g = context.getResources().getColor(R.color.f36036su);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f318027d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        z7 holder = (z7) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ar1 ar1Var = (ar1) ((ArrayList) this.f318027d).get(i16);
        String name = ar1Var.f395029f;
        kotlin.jvm.internal.o.f(name, "name");
        holder.f318766d.setText(e7.a(name, this.f318029f, this.f318030g));
        holder.itemView.setOnClickListener(new a8(ar1Var, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.dso, null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new z7(this, viewInflate);
    }
}
