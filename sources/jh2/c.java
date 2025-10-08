package jh2;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import hh2.z;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.i52;

/* loaded from: classes9.dex */
public final class c extends c2 {

    /* renamed from: d */
    public final z f280038d;

    /* renamed from: e */
    public int f280039e;

    /* renamed from: f */
    public final LinkedList f280040f;

    public c(i52 parentTab, z viewCallback) {
        o.g(parentTab, "parentTab");
        o.g(viewCallback, "viewCallback");
        this.f280038d = viewCallback;
        LinkedList linkedList = new LinkedList();
        this.f280040f = linkedList;
        if (parentTab.getList(6).isEmpty()) {
            return;
        }
        linkedList.add(0, parentTab);
        LinkedList list = parentTab.getList(6);
        o.f(list, "getSub_tab_list(...)");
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
        return this.f280040f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        a holder = (a) h3Var;
        o.g(holder, "holder");
        Object obj = this.f280040f.get(i16);
        o.f(obj, "get(...)");
        i52 i52Var = (i52) obj;
        TextView textView = holder.f280033d;
        if (i16 == 0) {
            textView.setText(textView.getContext().getResources().getString(R.string.dzf));
        } else {
            textView.setText(i52Var.getString(1));
        }
        int i17 = this.f280039e;
        View view = holder.f280034e;
        if (i17 == i16) {
            view.setBackground(view.getContext().getResources().getDrawable(R.drawable.asn));
            textView.setTextColor(Color.parseColor("#E6000000"));
        } else {
            view.setBackground(view.getContext().getResources().getDrawable(R.drawable.asm));
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.ta));
        }
        holder.itemView.setOnClickListener(new b(this, i16, i52Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.cx5, null);
        o.f(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
