package com.tencent.mm.plugin.mv.ui.shake;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class t extends c2 {

    /* renamed from: d */
    public final s f142147d;

    /* renamed from: e */
    public final int f142148e;

    /* renamed from: f */
    public final ArrayList f142149f;

    /* renamed from: g */
    public int f142150g;

    public t(s itemClickListener, int i16) {
        kotlin.jvm.internal.o.g(itemClickListener, "itemClickListener");
        this.f142147d = itemClickListener;
        this.f142148e = i16;
        this.f142149f = new ArrayList();
        this.f142150g = -1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f142149f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        r holder = (r) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f142149f;
        CharSequence charSequence = (CharSequence) arrayList.get(i16);
        TextView textView = holder.f142146d;
        textView.setText(charSequence);
        textView.setContentDescription((CharSequence) arrayList.get(i16));
        if (i16 == this.f142150g && this.f142148e == 1) {
            textView.setTextColor(-16777216);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (this.f142148e == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cmr, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new r(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.cmq, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new r(this, viewInflate2);
    }
}
