package od2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import wq4.by2;
import wq4.cy2;

/* loaded from: classes7.dex */
public final class c extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f318033d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public di5.l f318034e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318033d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        String string;
        String string2;
        a holder = (a) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f318033d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        qd2.k kVar = (qd2.k) obj;
        holder.f317969g = kVar;
        by2 by2Var = (by2) kVar.f335596d.getCustom(1);
        cy2 cy2Var = kVar.f335596d;
        if (by2Var == null || (string = by2Var.getString(12)) == null) {
            by2 by2Var2 = (by2) cy2Var.getCustom(1);
            string = by2Var2 != null ? by2Var2.getString(1) : null;
            if (string == null) {
                string = "";
            }
        }
        holder.f317966d.setText(string);
        by2 by2Var3 = (by2) cy2Var.getCustom(1);
        holder.f317967e.setVisibility(by2Var3 != null && by2Var3.getInteger(10) == 1 ? 0 : 8);
        by2 by2Var4 = (by2) cy2Var.getCustom(1);
        String str = (by2Var4 == null || (string2 = by2Var4.getString(2)) == null) ? "" : string2;
        bv4.m mVarC = bv4.n0.c(v52.d5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        v52.d5.M8((v52.d5) mVarC, str, holder.f317968f, null, 4, null);
        holder.itemView.setOnClickListener(new b(this, kVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.aju, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
