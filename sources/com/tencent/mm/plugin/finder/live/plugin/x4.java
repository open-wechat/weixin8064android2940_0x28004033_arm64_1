package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import wq4.ky1;

/* loaded from: classes.dex */
public final class x4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f108949d;

    /* renamed from: e */
    public final String f108950e;

    /* renamed from: f */
    public final ArrayList f108951f;

    public x4(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f108949d = context;
        this.f108950e = "Finder.FinderLiveAnchorCloseBannerAdapter";
        this.f108951f = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f108951f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ky1 ky1Var = (ky1) ph5.n0.Y(this.f108951f, i16);
        if (ky1Var != null) {
            MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) holder.itemView.findViewById(R.id.fn3);
            kotlin.jvm.internal.o.d(mMRoundCornerImageView);
            s65.a1.h(mMRoundCornerImageView, new v4(ky1Var));
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarE = p1Var.e();
            String string = ky1Var.getString(1);
            if (string == null) {
                string = "";
            }
            dVarE.c(new oe2.z3(string, com.tencent.mm.plugin.finder.storage.f40.f119621e), mMRoundCornerImageView, p1Var.h(oe2.o1.f319025d));
            String string2 = ky1Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            mMRoundCornerImageView.setTag(R.id.e72, string2);
            mMRoundCornerImageView.setRadius(is4.a.b(this.f108949d, 10));
            NeatTextView neatTextView = (NeatTextView) holder.itemView.findViewById(R.id.fn4);
            String string3 = ky1Var.getString(2);
            neatTextView.b(string3 != null ? string3 : "");
            holder.itemView.setOnClickListener(new w4(this, ky1Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f108949d).inflate(R.layout.alh, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new u4(viewInflate);
    }
}
