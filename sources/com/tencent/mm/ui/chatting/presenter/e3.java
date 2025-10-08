package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import pp2.f5;

/* loaded from: classes7.dex */
public class e3 extends s {

    /* renamed from: p, reason: collision with root package name */
    public final HashSet f189893p;

    /* renamed from: q, reason: collision with root package name */
    public final int f189894q;

    public e3(Context context) {
        super(context);
        this.f189893p = new HashSet();
        this.f189894q = -1;
    }

    @Override // ox4.e
    public void a(boolean z16) {
        this.f189997f.O(z16);
        ((rd5.t0) rd5.t0.f344539d).h(new w2(this, z16), "HistoryLoadData");
    }

    @Override // ox4.e
    public String b() {
        return this.f189995d.getString(R.string.f45962hq);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 c(ViewGroup viewGroup, int i16) {
        return new d3(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f45577d34, viewGroup, false));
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
        d3 d3Var = (d3) e0Var;
        b3 b3Var = (b3) i(i16);
        b3Var.getClass();
        if (x8.K0(null) || !x8.K0(b3Var.f189871k)) {
            d3Var.f189885m.setVisibility(8);
        } else {
            d3Var.f189885m.setVisibility(0);
            d3Var.f189885m.setText("");
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.o0 o0VarYa = com.tencent.mm.modelimage.c2.ya();
        String str = b3Var.f189872l;
        Context context = this.f189995d;
        Bitmap bitmapE0 = o0VarYa.e0(null, str, is4.a.g(context), false);
        if (bitmapE0 == null || bitmapE0.isRecycled()) {
            int i18 = b3Var.f186765b;
            if (i18 == 119 || i18 == 120) {
                ((f5) bv4.n0.c(f5.class)).getClass();
                b32.l.f11570a.d(b3Var.f189872l, d3Var.f189884i, oe2.o1.C);
            } else {
                Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(b3Var.f189870j, 1, is4.a.g(context));
                c3 c3Var = b3Var.f189873m;
                boolean z16 = c3Var != null && c3Var.f189878a;
                String strB = vj.c.b(b3Var.f189872l, 4, z16);
                if (bitmapGa == null || bitmapGa.isRecycled()) {
                    int i19 = z16 ? 4 : 0;
                    wu0.f fVar = new wu0.f();
                    fVar.f417294o = R.color.f35653i1;
                    fVar.f417282c = true;
                    fVar.f417285f = au.a.b(strB);
                    int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
                    int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
                    fVar.f417289j = iB;
                    fVar.f417290k = iB2;
                    fVar.f417305z = new xp4.m0(i19);
                    fVar.A = new xp4.v(i19);
                    fVar.f417280a = true;
                    vu0.a.b().h(strB, d3Var.f189884i, fVar.a());
                } else {
                    d3Var.f189884i.setImageBitmap(bitmapGa);
                }
            }
        } else {
            d3Var.f189884i.setImageBitmap(bitmapE0);
        }
        TextView textView = d3Var.f189886n;
        String str2 = b3Var.f189871k;
        textView.setText(str2 != null ? str2 : "");
        d3Var.h(d3Var.f189886n, this.f189998g.f186798e);
    }

    @Override // ox4.e
    public String g() {
        return this.f189995d.getString(R.string.f45962hq);
    }

    @Override // ox4.e
    public int getType() {
        HashSet hashSet = this.f189893p;
        hashSet.add(5);
        hashSet.add(7);
        hashSet.add(27);
        hashSet.add(26);
        hashSet.add(97);
        hashSet.add(15);
        hashSet.add(4);
        hashSet.add(68);
        hashSet.add(119);
        hashSet.add(120);
        return -1;
    }

    @Override // ox4.e
    public com.tencent.mm.ui.chatting.adapter.i0 h() {
        return new z2(this);
    }
}
