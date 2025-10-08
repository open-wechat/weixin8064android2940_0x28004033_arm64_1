package vk2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.p7;
import oe2.p3;
import oe2.r4;
import pp2.f5;
import v52.d5;
import wk2.d4;
import wq4.in2;

/* loaded from: classes3.dex */
public final class v1 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final d4 f383912d;

    public v1(d4 labelHolder) {
        kotlin.jvm.internal.o.g(labelHolder, "labelHolder");
        this.f383912d = labelHolder;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f383912d.f392854f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        u1 holder = (u1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        in2 labelItem = (in2) this.f383912d.f392854f.get(i16);
        kotlin.jvm.internal.o.g(labelItem, "labelItem");
        View view = holder.f383907d;
        TextView textView = (TextView) view.findViewById(R.id.s7s);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(textView);
        fVar.g(textView, 14.0f);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.s7r);
        kotlin.jvm.internal.o.d(weImageView);
        fVar.j(weImageView, 15.0f, 15.0f);
        String string = labelItem.getString(0);
        if (string != null) {
            textView.setText(string);
        }
        String string2 = labelItem.getString(0);
        in2 in2Var = holder.f383908e.f383912d.f392855g;
        if (kotlin.jvm.internal.o.b(string2, in2Var != null ? in2Var.getString(0) : null)) {
            textView.setTextColor(view.getContext().getColor(R.color.UN_BW_0_Alpha_0_9));
            weImageView.setAlpha(0.9f);
            sj.a(textView);
        } else {
            textView.setTextColor(view.getContext().getColor(R.color.UN_BW_0_Alpha_0_3));
            weImageView.setAlpha(0.3f);
            sj.c(textView);
        }
        String string3 = labelItem.getString(3);
        if (string3 == null || string3.length() == 0) {
            weImageView.setVisibility(8);
        } else {
            weImageView.setVisibility(0);
            ((gj0.b) new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(((p7) ((d5) bv4.n0.c(d5.class))).aa(labelItem.getString(3), f40.f119622f))).c(weImageView);
        }
        view.setOnClickListener(new s1(holder, labelItem));
        s65.a1.h(view, new t1(labelItem));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45054dt0, (ViewGroup) null, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMarginEnd(is4.a.b(parent.getContext(), 20));
        viewInflate.setLayoutParams(marginLayoutParams);
        return new u1(this, viewInflate);
    }
}
