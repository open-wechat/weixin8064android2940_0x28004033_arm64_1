package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import oe2.z3;
import pp2.f5;

/* loaded from: classes7.dex */
public class t2 extends s {

    /* renamed from: p */
    public final int f190012p;

    public t2(Context context) {
        super(context);
        this.f190012p = -1;
    }

    @Override // ox4.e
    public void a(boolean z16) {
        this.f189997f.O(z16);
        ((rd5.t0) rd5.t0.f344539d).h(new m2(this, z16), "HistoryLoadData");
    }

    @Override // ox4.e
    public String b() {
        return this.f189995d.getString(R.string.me_);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 c(ViewGroup viewGroup, int i16) {
        return new s2(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d34, viewGroup, false));
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public void d(h3 h3Var, int i16, int i17) {
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 e(ViewGroup viewGroup, int i16) {
        return null;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public void f(com.tencent.mm.ui.chatting.adapter.e0 e0Var, int i16, int i17) {
        s2 s2Var = (s2) e0Var;
        r2 r2Var = (r2) i(i16);
        s2Var.f186759f.setText(p6.c(this.f189995d, r2Var.f186764a));
        q2 q2Var = r2Var.f189991j;
        q2 q2Var2 = q2.SHOP;
        oe2.p1 p1Var = oe2.p1.f319052a;
        ImageView imageView = s2Var.f190007i;
        if (q2Var == q2Var2) {
            fj0.d dVarG = p1Var.g();
            ((f5) bv4.n0.c(f5.class)).getClass();
            dVarG.c(new z3(r2Var.f189992k, f40.f119622f), imageView, p1Var.h(oe2.o1.f319034p));
        } else {
            fj0.d dVarF = p1Var.f();
            ((f5) bv4.n0.c(f5.class)).getClass();
            dVarF.c(new z3(r2Var.f189992k, f40.f119622f), imageView, p1Var.h(oe2.o1.f319034p));
        }
        String str = r2Var.f189993l;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        TextView textView = s2Var.f190008m;
        textView.setText(str);
        s2Var.h(textView, this.f189998g.f186798e);
    }

    @Override // ox4.e
    public String g() {
        return this.f189995d.getString(R.string.me_);
    }

    @Override // ox4.e
    public int getType() {
        return 0;
    }

    @Override // ox4.e
    public com.tencent.mm.ui.chatting.adapter.i0 h() {
        return new p2(this);
    }
}
