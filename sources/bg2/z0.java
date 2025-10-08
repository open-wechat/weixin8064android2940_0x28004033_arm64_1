package bg2;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.i52;

/* loaded from: classes9.dex */
public final class z0 extends c2 {

    /* renamed from: d */
    public final i52 f15671d;

    /* renamed from: e */
    public int f15672e;

    /* renamed from: f */
    public final LinkedList f15673f;

    /* renamed from: g */
    public final /* synthetic */ q1 f15674g;

    public z0(q1 q1Var, i52 parentTab) {
        kotlin.jvm.internal.o.g(parentTab, "parentTab");
        this.f15674g = q1Var;
        this.f15671d = parentTab;
        this.f15673f = new LinkedList();
        if (parentTab.getList(6).isEmpty()) {
            return;
        }
        i52 i52Var = new i52();
        byte[] byteArray = parentTab.toByteArray();
        if (byteArray != null) {
            try {
                i52Var.parseFrom(byteArray);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        i52Var.getList(6).clear();
        this.f15673f.add(0, i52Var);
        LinkedList linkedList = this.f15673f;
        LinkedList list = this.f15671d.getList(6);
        kotlin.jvm.internal.o.f(list, "getSub_tab_list(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String string = ((i52) obj).getString(1);
            if (!(string == null || string.length() == 0)) {
                arrayList.add(obj);
            }
        }
        linkedList.addAll(arrayList);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f15673f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        a1 holder = (a1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f15673f.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        i52 i52Var = (i52) obj;
        TextView textView = holder.f15486d;
        if (i16 == 0) {
            textView.setText(textView.getContext().getResources().getString(R.string.dzf));
        } else {
            textView.setText(i52Var.getString(1));
        }
        int i17 = this.f15672e;
        View view = holder.f15487e;
        if (i17 == i16) {
            view.setBackground(view.getContext().getResources().getDrawable(R.drawable.asn));
            textView.setTextColor(Color.parseColor("#E6000000"));
        } else {
            view.setBackground(view.getContext().getResources().getDrawable(R.drawable.asm));
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.ta));
        }
        View view2 = holder.itemView;
        q1 q1Var = this.f15674g;
        view2.setOnClickListener(new x0(this, i16, q1Var, i52Var));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "live_tab_page_label");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 25388);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(holder.itemView, ph5.c1.j(new oh5.l("comment_scene", Integer.valueOf(q1Var.a().getInteger(5))), new oh5.l("live_tab_id", Integer.valueOf(i52Var.getInteger(0)))));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(holder.itemView, new y0(q1Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.cx5, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new a1(viewInflate);
    }
}
