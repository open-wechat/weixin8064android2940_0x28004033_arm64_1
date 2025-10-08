package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class bc extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f123872d;

    /* renamed from: e */
    public final /* synthetic */ dc f123873e;

    public bc(dc dcVar, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f123873e = dcVar;
        this.f123872d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f123873e.f124041r).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        yb holder = (yb) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        dc dcVar = this.f123873e;
        wb wbVar = (wb) ((ArrayList) dcVar.f124041r).get(i16);
        qd2.k0 k0Var = new qd2.k0(wbVar.f125251a);
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = holder.f125366d;
        finderLiveShoppingCouponView.c(k0Var, false, false);
        finderLiveShoppingCouponView.setVisibility(0);
        finderLiveShoppingCouponView.setCallback(new ac(dcVar, this, wbVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f123872d).inflate(R.layout.df0, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new yb(this, viewInflate);
    }
}
