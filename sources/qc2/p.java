package qc2;

import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.LinkedHashMap;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import wq4.jo1;
import wq4.q00;

/* loaded from: classes.dex */
public final class p extends c2 {

    /* renamed from: d */
    public final /* synthetic */ f0 f335507d;

    public p(f0 f0Var) {
        this.f335507d = f0Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f335507d.f335464k.f335479c.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        String string;
        q holder = (q) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        f0 f0Var = this.f335507d;
        LinkedHashMap linkedHashMap = f0Var.f335473t;
        MMEditText mMEditText = holder.f335509e;
        TextWatcher textWatcher = (TextWatcher) linkedHashMap.get(mMEditText);
        if (textWatcher != null) {
            mMEditText.removeTextChangedListener(textWatcher);
        }
        Object obj = f0Var.f335464k.f335479c.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        f fVar = (f) obj;
        boolean z16 = fVar.f335452a;
        LinkedHashMap linkedHashMap2 = f0Var.f335467n;
        q00 q00Var = fVar.f335453b;
        jo1 jo1Var = (jo1) linkedHashMap2.get(q00Var.getString(0));
        gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(jo1Var != null ? jo1Var.getString(2) : null, f40.f119622f));
        ImageView imageView = holder.f335508d;
        kotlin.jvm.internal.o.f(imageView, "<get-giftThumb>(...)");
        ((gj0.b) cVarA).c(imageView);
        holder.f335511g.setText(String.valueOf(jo1Var != null ? Integer.valueOf((int) jo1Var.getFloat(9)) : null));
        mMEditText.setText(String.valueOf(q00Var.getInteger(1)), TextView.BufferType.EDITABLE);
        TextView textView = holder.f335510f;
        kotlin.jvm.internal.o.f(textView, "<get-giftNameTv>(...)");
        sj.a(textView);
        if (jo1Var == null || (string = jo1Var.getString(8)) == null) {
            string = "";
        }
        textView.setText(string);
        CheckBox checkBox = holder.f335512h;
        checkBox.setChecked(z16);
        checkBox.setOnClickListener(new k(holder, q00Var, f0Var, fVar));
        mMEditText.setFilters((InputFilter[]) ((oh5.n) f0Var.f335474u).getValue());
        o oVar = new o(fVar, f0Var);
        f0Var.f335473t.put(mMEditText, oVar);
        mMEditText.addTextChangedListener(oVar);
        mMEditText.setTag(Integer.valueOf(i16));
        mMEditText.setOnFocusChangeListener(new l(f0Var));
        WeImageView weImageView = holder.f335515n;
        weImageView.clearColorFilter();
        if (q00Var.getInteger(1) == 0) {
            weImageView.setAlpha(0.3f);
        } else {
            weImageView.setAlpha(1.0f);
        }
        holder.f335513i.setOnClickListener(new m(q00Var, f0Var, holder, fVar));
        holder.f335514m.setOnClickListener(new n(q00Var, f0Var, holder, fVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.as0, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new q(viewInflate);
    }
}
