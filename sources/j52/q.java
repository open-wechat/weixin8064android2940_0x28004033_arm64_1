package j52;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.jo1;
import wq4.q00;

/* loaded from: classes.dex */
public final class q extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f277176d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f277177e;

    public q(v1 v1Var) {
        this.f277177e = v1Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f277176d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        String string;
        p holder = (p) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f277176d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        q00 q00Var = (q00) obj;
        jo1 jo1Var = (jo1) this.f277177e.E.get(q00Var.getString(0));
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(jo1Var != null ? jo1Var.getString(2) : null, f40.f119622f));
        ImageView imageView = holder.f277153d;
        kotlin.jvm.internal.o.f(imageView, "<get-giftThumb>(...)");
        ((gj0.b) cVarA).c(imageView);
        holder.f277156g.setText(String.valueOf(jo1Var != null ? Integer.valueOf((int) jo1Var.getFloat(9)) : null));
        md2.k4 k4Var = md2.k4.f304092a;
        TextView textView = holder.f277154e;
        k4Var.a3(textView);
        textView.setText("x" + q00Var.getInteger(1));
        if (jo1Var == null || (string = jo1Var.getString(8)) == null) {
            string = "";
        }
        holder.f277155f.setText(string);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.arx, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new p(viewInflate);
    }

    public final void v() {
        v1 v1Var = this.f277177e;
        LinkedList linkedList = v1Var.D;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((q00) obj).getInteger(1) > 0) {
                arrayList.add(obj);
            }
        }
        this.f277176d = new LinkedList(arrayList);
        notifyDataSetChanged();
        v1Var.G3().post(new s(v1Var));
    }
}
