package te2;

import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.LinkedList;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import wq4.jo1;
import wq4.q00;

/* loaded from: classes.dex */
public final class c3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: e, reason: collision with root package name */
    public di5.a f363887e;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f363886d = oh5.h.a(v2.f364093d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f363888f = oh5.h.a(x2.f364127d);

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return v().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        u2 holder = (u2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = v().get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        t2 t2Var = (t2) obj;
        boolean z16 = t2Var.f364069a;
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
        jo1 jo1Var = t2Var.f364072d;
        gj0.c cVarA = m1Var.a(new z3(jo1Var.getString(2), f40.f119622f));
        ImageView imageView = holder.f364078d;
        kotlin.jvm.internal.o.f(imageView, "<get-giftThumb>(...)");
        ((gj0.b) cVarA).c(imageView);
        holder.f364081g.setText(String.valueOf((int) jo1Var.getFloat(9)));
        q00 q00Var = t2Var.f364071c;
        String strValueOf = String.valueOf(q00Var.getInteger(1));
        TextView.BufferType bufferType = TextView.BufferType.EDITABLE;
        MMEditText mMEditText = holder.f364079e;
        mMEditText.setText(strValueOf, bufferType);
        TextView textView = holder.f364080f;
        kotlin.jvm.internal.o.f(textView, "<get-giftNameTv>(...)");
        sj.a(textView);
        String string = jo1Var.getString(8);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
        CheckBox checkBox = holder.f364082h;
        checkBox.setChecked(z16);
        checkBox.setOnClickListener(new y2(holder, q00Var, this, t2Var));
        mMEditText.setFilters((InputFilter[]) ((oh5.n) this.f363888f).getValue());
        mMEditText.setTag(Integer.valueOf(i16));
        WeImageView weImageView = holder.f364085n;
        weImageView.clearColorFilter();
        if (q00Var.getInteger(1) == 0) {
            weImageView.setAlpha(0.3f);
        } else {
            weImageView.setAlpha(1.0f);
        }
        holder.f364083i.setOnClickListener(new z2(q00Var, holder, t2Var, this));
        holder.f364084m.setOnClickListener(new a3(q00Var, holder, t2Var, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.f44984as0, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        u2 u2Var = new u2(viewInflate);
        u2Var.f364079e.addTextChangedListener(new b3(this, u2Var));
        return u2Var;
    }

    public final LinkedList v() {
        return (LinkedList) ((oh5.n) this.f363886d).getValue();
    }
}
