package com.tencent.mm.plugin.finder.live.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.xi2;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class s1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final ArrayList f113096d = new ArrayList();

    /* renamed from: e */
    public final /* synthetic */ f2 f113097e;

    public s1(f2 f2Var) {
        this.f113097e = f2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f113096d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        t1 holder = (t1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f113096d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        zo1 zo1Var = (zo1) obj;
        holder.f113177d = zo1Var;
        View view = holder.itemView;
        f2 f2Var = this.f113097e;
        f2Var.getClass();
        ah0.v.V(new e2(view, f2Var, zo1Var));
        StringBuilder sb6 = new StringBuilder("adPartner, index: ");
        sb6.append(i16);
        sb6.append(", nickname: ");
        sb6.append(zo1Var.getString(1));
        sb6.append(", isFollow: ");
        sb6.append(zo1Var.getBoolean(4));
        sb6.append(", type: ");
        sb6.append(zo1Var.getInteger(5));
        sb6.append(", authDesc: ");
        xi2 xi2Var = (xi2) zo1Var.getCustom(2);
        sb6.append(xi2Var != null ? xi2Var.getString(0) : null);
        sb6.append(", authType: ");
        xi2 xi2Var2 = (xi2) zo1Var.getCustom(2);
        sb6.append(xi2Var2 != null ? Integer.valueOf(xi2Var2.getInteger(1)) : null);
        sb6.append(", authUrl: ");
        xi2 xi2Var3 = (xi2) zo1Var.getCustom(2);
        sb6.append(xi2Var3 != null ? xi2Var3.getString(2) : null);
        sb6.append(" avatarUrl: ");
        sb6.append(zo1Var.getString(3));
        com.tencent.mm.sdk.platformtools.m2.j(f2Var.f111743c, sb6.toString(), null);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.al6, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new t1(this.f113097e, viewInflate);
    }
}
