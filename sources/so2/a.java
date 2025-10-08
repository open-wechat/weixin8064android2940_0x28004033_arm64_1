package so2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import bv4.m;
import bv4.n0;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.List;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.c1;
import pp2.w5;
import wq4.al2;
import wq4.yp3;

/* loaded from: classes.dex */
public final class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.djh;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) {
        b item = (b) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.t_l);
        yp3 yp3Var = item.f357722d;
        int integer = yp3Var.getInteger(5);
        Context context = holder.f20431e;
        if (integer == 1) {
            textView.setTextColor(context.getResources().getColor(R.color.LinkFinder_100));
        } else {
            textView.setTextColor(context.getResources().getColor(R.color.abw));
        }
        m mVarC = n0.c(w5.class);
        o.f(mVarC, "getService(...)");
        w5 w5Var = (w5) mVarC;
        String string = yp3Var.getString(4);
        if (string == null) {
            string = "";
        }
        textView.setText(w5.u5(w5Var, string, (int) textView.getTextSize(), false, null, 0, null, 60, null));
        o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        ((kq1.a) ((v) n0.c(v.class))).pe(holder.itemView, "finder_user_interact_record");
        v vVar = (v) n0.c(v.class);
        View view = holder.itemView;
        l[] lVarArr = new l[3];
        lVarArr[0] = new l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[1] = new l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[2] = new l("interaction_icon_type", Integer.valueOf(yp3Var.getInteger(0)));
        ((kq1.a) vVar).Xd(view, c1.j(lVarArr));
        ((kq1.a) ((v) n0.c(v.class))).xd(holder.itemView, 40, 1, false);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }
}
