package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class c0 extends s {

    /* renamed from: p, reason: collision with root package name */
    public final int f189874p;

    /* renamed from: q, reason: collision with root package name */
    public final int f189875q;

    public c0(Context context) {
        super(context);
        this.f189874p = -1;
        this.f189875q = -1;
    }

    @Override // ox4.e
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileHistoryListPresenter", "[loadData] isFirst:%s", Boolean.valueOf(z16));
        this.f189997f.O(z16);
        ((rd5.t0) rd5.t0.f344539d).h(new w(this, z16), "HistoryLoadData");
    }

    @Override // ox4.e
    public String b() {
        return this.f189995d.getString(R.string.f45959hn);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 c(ViewGroup viewGroup, int i16) {
        return new b0(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.acy, viewGroup, false));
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
        b0 b0Var = (b0) e0Var;
        a0 a0Var = (a0) i(i16);
        if (x8.K0(a0Var.f189856k)) {
            b0Var.f189865m.setVisibility(8);
        } else {
            b0Var.f189865m.setVisibility(0);
            String str = a0Var.f189856k;
            if (str == null) {
                str = "";
            }
            b0Var.f189865m.setText(str);
        }
        b0Var.f189864i.setImageResource(a0Var.f189855j);
    }

    @Override // ox4.e
    public String g() {
        return this.f189995d.getString(R.string.f45959hn);
    }

    @Override // ox4.e
    public int getType() {
        return 6;
    }

    @Override // ox4.e
    public com.tencent.mm.ui.chatting.adapter.i0 h() {
        return new z(this);
    }
}
