package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class c2 extends s {

    /* renamed from: p */
    public final int f189877p;

    public c2(Context context) {
        super(context);
        this.f189877p = -1;
    }

    @Override // ox4.e
    public void a(boolean z16) {
        this.f189997f.O(z16);
        ((rd5.t0) rd5.t0.f344539d).h(new w1(this, z16), "HistoryLoadData");
    }

    @Override // ox4.e
    public String b() {
        return this.f189995d.getString(R.string.hp);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 c(ViewGroup viewGroup, int i16) {
        return new b2(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d34, viewGroup, false));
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
        b2 b2Var = (b2) e0Var;
        a2 a2Var = (a2) i(i16);
        TextView textView = b2Var.f186759f;
        long j16 = a2Var.f186764a;
        Context context = this.f189995d;
        textView.setText(p6.c(context, j16));
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        Bitmap bitmapE0 = com.tencent.mm.modelimage.c2.ya().e0(null, a2Var.f189860l, is4.a.g(context), false);
        ImageView imageView = b2Var.f189868i;
        if (bitmapE0 == null || bitmapE0.isRecycled()) {
            Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(a2Var.f189858j, 1, is4.a.g(context));
            if (bitmapGa == null || bitmapGa.isRecycled()) {
                imageView.setImageResource(R.raw.app_attach_file_icon_webpage);
            } else {
                imageView.setImageBitmap(bitmapGa);
            }
        } else {
            imageView.setImageBitmap(bitmapE0);
        }
        String str = a2Var.f189859k;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        TextView textView2 = b2Var.f189869m;
        textView2.setText(str);
        b2Var.h(textView2, this.f189998g.f186798e);
    }

    @Override // ox4.e
    public String g() {
        return this.f189995d.getString(R.string.hp);
    }

    @Override // ox4.e
    public int getType() {
        return 3;
    }

    @Override // ox4.e
    public com.tencent.mm.ui.chatting.adapter.i0 h() {
        return new z1(this);
    }
}
