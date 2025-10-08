package ge2;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.e70;
import wq4.ij1;
import wq4.jo1;

/* loaded from: classes.dex */
public final class b extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.aps;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        String string2;
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.grn);
        TextView textView = (TextView) holder.n(R.id.grl);
        TextView textView2 = (TextView) holder.n(R.id.grc);
        jo1 jo1VarA = d.f237729f.a(item);
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        String string3 = "";
        if (jo1VarA == null || (string = jo1VarA.getString(2)) == null) {
            string = "";
        }
        z3 z3Var = new z3(string, f40.f119622f);
        kotlin.jvm.internal.o.d(imageView);
        dVarE.c(z3Var, imageView, p1Var.h(o1.f319026e));
        ij1 ij1Var = item.f237730d;
        String string4 = ij1Var.getString(1);
        if (string4 == null) {
            string4 = "";
        }
        textView.setText(string4);
        if (!((ij1Var.getInteger(3) & 2) > 0)) {
            textView2.setText("");
            return;
        }
        e70 e70Var = item.f237731e;
        if (e70Var != null && (string2 = e70Var.getString(2)) != null) {
            string3 = string2;
        }
        if (string3.length() == 0) {
            string3 = holder.f20431e.getString(R.string.ddk);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
        }
        textView2.setText(string3);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
