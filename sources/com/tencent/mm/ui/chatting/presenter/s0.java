package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class s0 extends s {

    /* renamed from: p */
    public final int f190004p;

    public s0(Context context) {
        super(context);
        this.f190004p = -1;
    }

    @Override // ox4.e
    public void a(boolean z16) {
        this.f189997f.O(z16);
        ((rd5.t0) rd5.t0.f344539d).h(new m0(this, z16), "HistoryLoadData");
    }

    @Override // ox4.e
    public String b() {
        return "\u793c\u7269";
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 c(ViewGroup viewGroup, int i16) {
        return new r0(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d34, viewGroup, false));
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
        r0 r0Var = (r0) e0Var;
        q0 q0Var = (q0) i(i16);
        r0Var.f186759f.setText(p6.c(this.f189995d, q0Var.f186764a));
        r0Var.f189987i.setImageResource(q0Var.f189978m);
        String str = q0Var.f189975j;
        TextView textView = r0Var.f189988m;
        if (str != "") {
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
            r0Var.h(textView, this.f189998g.f186798e);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        r0Var.f189989n.setText(q0Var.f189976k);
    }

    @Override // ox4.e
    public String g() {
        return this.f189995d.getString(R.string.me8);
    }

    @Override // ox4.e
    public int getType() {
        return 0;
    }

    @Override // ox4.e
    public com.tencent.mm.ui.chatting.adapter.i0 h() {
        return new p0(this);
    }
}
