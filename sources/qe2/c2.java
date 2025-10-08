package qe2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.List;
import oe2.z3;

/* loaded from: classes.dex */
public final class c2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f336105d = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f336105d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        b2 holder = (b2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        te2.t2 giftItem = (te2.t2) ((ArrayList) this.f336105d).get(i16);
        kotlin.jvm.internal.o.g(giftItem, "giftItem");
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        z3 z3Var = new z3(giftItem.f364072d.getString(2), f40.f119622f);
        ImageView giftIcon = holder.f336096d;
        kotlin.jvm.internal.o.f(giftIcon, "giftIcon");
        dVarE.c(z3Var, giftIcon, p1Var.h(oe2.o1.f319037s));
        holder.f336097e.setText("X" + giftItem.f364071c.getInteger(1) + ' ');
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.des, (ViewGroup) null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new b2(viewInflate);
    }
}
