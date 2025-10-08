package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;
import wq4.k52;

/* loaded from: classes3.dex */
public final class ll extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final k52 f98280e;

    public ll(k52 k52Var) {
        this.f98280e = k52Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45065b03;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        sf2.r2 item = (sf2.r2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.fmv);
        TextView textView2 = (TextView) holder.n(R.id.fmt);
        k52 k52Var = item.f355564d;
        if (textView2 != null) {
            textView2.setText(k52Var.getString(1));
        }
        k52 k52Var2 = this.f98280e;
        if (k52Var2 != null) {
            if (!(k52Var2.getInteger(0) == -1)) {
                if (k52Var2.getInteger(0) == k52Var.getInteger(0)) {
                    k52 k52Var3 = (k52) k52Var2.getCustom(3);
                    if (k52Var3 != null && k52Var3.getInteger(4) == 1) {
                        Context context = textView.getContext();
                        Object[] objArr = new Object[1];
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(k52Var2.getString(1));
                        sb6.append('-');
                        k52 k52Var4 = (k52) k52Var2.getCustom(3);
                        sb6.append(k52Var4 != null ? k52Var4.getString(1) : null);
                        objArr[0] = sb6.toString();
                        string = context.getString(R.string.eft, objArr);
                    } else {
                        Context context2 = textView.getContext();
                        Object[] objArr2 = new Object[1];
                        k52 k52Var5 = (k52) k52Var2.getCustom(3);
                        objArr2[0] = k52Var5 != null ? k52Var5.getString(1) : null;
                        string = context2.getString(R.string.eft, objArr2);
                    }
                    kotlin.jvm.internal.o.d(string);
                    textView.setVisibility(0);
                    textView.setText(string);
                    return;
                }
            }
        }
        textView.setVisibility(8);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
