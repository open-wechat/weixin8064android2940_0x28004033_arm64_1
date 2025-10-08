package od2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.LinkedList;
import wq4.k91;

/* loaded from: classes.dex */
public final class v8 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public di5.l f318643d;

    /* renamed from: e, reason: collision with root package name */
    public di5.p f318644e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f318645f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f318646g = 1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f318647h;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318645f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((k91) this.f318645f.get(i16)).getInteger(2);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof q8)) {
            if (holder instanceof p8) {
                p8 p8Var = (p8) holder;
                p8Var.itemView.setOnClickListener(new s8(this, i16, p8Var));
                return;
            }
            return;
        }
        q8 q8Var = (q8) holder;
        k91 k91Var = i16 >= 0 && i16 < getItemCount() ? (k91) this.f318645f.get(i16) : null;
        if (k91Var != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.l().c(new oe2.w(k91Var.getString(1), null, 2, null), q8Var.f318498d, p1Var.h(oe2.o1.f319033o));
            q8Var.f318499e.setText(k91Var.getString(0));
            String strK1 = md2.k4.f304092a.k1(k91Var.getInteger(2));
            boolean z16 = strK1.length() == 0;
            TextView textView = q8Var.f318500f;
            if (z16) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(strK1);
            }
            int integer = k91Var.getInteger(2);
            int i17 = this.f318646g;
            WeImageView weImageView = q8Var.f318501g;
            if (integer == i17) {
                weImageView.setVisibility(0);
            } else {
                weImageView.setVisibility(4);
            }
            q8Var.itemView.setTag(k91Var);
        }
        q8Var.itemView.setOnClickListener(new t8(this, q8Var));
        q8Var.itemView.setOnLongClickListener(new u8(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 10001) {
            View viewInflate = View.inflate(parent.getContext(), R.layout.b1b, null);
            kotlin.jvm.internal.o.d(viewInflate);
            return new p8(this, viewInflate);
        }
        View viewInflate2 = View.inflate(parent.getContext(), R.layout.b1d, null);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new q8(this, viewInflate2);
    }

    public final void v(int i16, LinkedList linkedList, boolean z16) {
        StringBuilder sb6 = new StringBuilder("updateAliasInfoList,ori size:");
        LinkedList linkedList2 = this.f318645f;
        sb6.append(linkedList2.size());
        sb6.append(",new size:");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        sb6.append(",curroleType:");
        sb6.append(this.f318646g);
        sb6.append(",roleType:");
        sb6.append(i16);
        sb6.append(",enableCreate:");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorRoleAdapter", sb6.toString(), null);
        this.f318646g = i16;
        this.f318647h = z16;
        if (linkedList != null) {
            linkedList2.clear();
            linkedList2.addAll(linkedList);
            if (md2.k4.f304092a.H(linkedList2)) {
                return;
            }
            k91 k91Var = new k91();
            k91Var.set(2, 10001);
            linkedList2.add(k91Var);
        }
    }
}
