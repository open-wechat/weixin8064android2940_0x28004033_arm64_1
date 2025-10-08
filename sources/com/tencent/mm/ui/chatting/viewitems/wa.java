package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.fy2;
import wq4.gy2;

/* loaded from: classes7.dex */
public class wa extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public MMTextView f192950b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f192951c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192952d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192953e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f192954f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f192955g;

    /* renamed from: h, reason: collision with root package name */
    public MMNeat7extView f192956h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f192957i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f192958j;

    /* renamed from: k, reason: collision with root package name */
    public int f192959k = 0;

    public wa a(View view, boolean z16) {
        super.create(view);
        this.clickArea = this.convertView.findViewById(R.id.bkg);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f192951c = (ImageView) view.findViewById(R.id.bj6);
        this.f192952d = (ImageView) view.findViewById(R.id.bj8);
        this.f192950b = (MMTextView) view.findViewById(R.id.bj7);
        this.f192955g = (LinearLayout) view.findViewById(R.id.f41635gq4);
        this.f192953e = (TextView) view.findViewById(R.id.f40326bj5);
        this.f192954f = (WeImageView) view.findViewById(R.id.f40325bj4);
        this.f192956h = (MMNeat7extView) view.findViewById(R.id.pum);
        this.f192957i = (TextView) view.findViewById(R.id.puk);
        this.f192958j = (ImageView) view.findViewById(R.id.pul);
        this.f192959k = com.tencent.mm.ui.chatting.l5.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }

    public void b(wa waVar, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str, a0 a0Var, boolean z16) {
        int i16;
        Bitmap bitmapE0;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameShareViewHolder", "null == content", null);
            return;
        }
        ((uw2.h) ((vw2.g) bv4.n0.c(vw2.g.class))).aa(qVarU, Long.valueOf(i8Var.P0()), 1);
        waVar.resetChatBubbleWidth(waVar.clickArea, waVar.f192959k);
        String str2 = qVarU.f347423f;
        if (str2 == null || str2.length() <= 0) {
            waVar.f192950b.setVisibility(8);
        } else {
            waVar.f192950b.setMaxLines(2);
            waVar.f192950b.setText(qVarU.m());
            waVar.f192950b.setVisibility(0);
        }
        waVar.f192956h.setVisibility(8);
        waVar.f192957i.setMaxLines(3);
        waVar.f192957i.setText(qVarU.f347427g);
        waVar.f192957i.setVisibility(0);
        com.tencent.mm.pluginsdk.ui.tools.g0 g0Var = (com.tencent.mm.pluginsdk.ui.tools.g0) qVarU.x(com.tencent.mm.pluginsdk.ui.tools.g0.class);
        String str3 = qVarU.f347415d;
        if (str3 == null || str3.length() == 0) {
            waVar.f192955g.setVisibility(0);
            i16 = 8;
            waVar.f192954f.setVisibility(8);
            waVar.f192953e.setVisibility(8);
            waVar.f192958j.setVisibility(8);
        } else {
            waVar.f192955g.setVisibility(0);
            waVar.f192958j.setVisibility(0);
            waVar.f192954f.setImageResource(R.drawable.f38032nu);
            Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(qVarU.f347415d, 2, is4.a.g(cVar.g()));
            if (bitmapGa != null && !bitmapGa.isRecycled()) {
                waVar.f192954f.setVisibility(0);
                WeImageView weImageView = waVar.f192954f;
                weImageView.setIconColor(cVar.g().getResources().getColor(R.color.a9e));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapGa);
                int dimension = (int) cVar.q().getDimension(R.dimen.f36742ja);
                bitmapDrawable.setBounds(0, 0, dimension, dimension);
                weImageView.setImageDrawable(bitmapDrawable);
                weImageView.setImageBitmap(bitmapGa);
            }
            waVar.f192953e.setVisibility(0);
            String str4 = qVarU.G;
            if (str4 == null) {
                waVar.f192953e.setText(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(cVar.g(), qVarU.f347415d));
            } else {
                waVar.f192953e.setText(str4);
            }
            if (g0Var.f181188i == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareViewHolder", "johnjh begin expose", null);
                com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(i8Var.V0(), i8Var.getMsgId());
                rn0.q qVarU2 = rn0.q.u(i8Var.X1());
                if (qVarU2 != null) {
                    com.tencent.mm.pluginsdk.ui.tools.g0 g0Var2 = (com.tencent.mm.pluginsdk.ui.tools.g0) qVarU2.x(com.tencent.mm.pluginsdk.ui.tools.g0.class);
                    g0Var2.f181188i = 1;
                    StringBuilder sb6 = new StringBuilder();
                    qVarU2.f(g0Var2);
                    g0Var2.c(sb6, qVarU2, null, null, 0, 0);
                    bb.a(sb6, i8VarCh);
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8VarCh, true);
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(g0Var.f181189j)) {
                    String str5 = g0Var.f181185f;
                    vw2.g gVar = (vw2.g) bv4.n0.c(vw2.g.class);
                    va vaVar = new va(i8Var);
                    uw2.h hVar = (uw2.h) gVar;
                    hVar.getClass();
                    fy2 fy2Var = new fy2();
                    fy2Var.f399494d = str5;
                    com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                    lVar.f66574a = fy2Var;
                    lVar.f66577d = 5020;
                    lVar.f66576c = "/cgi-bin/mmgame-bin/gameshareappsvr/gamesharefirstexpose";
                    lVar.f66575b = new gy2();
                    lVar.f66578e = 0;
                    lVar.f66579f = 0;
                    com.tencent.mm.modelbase.c3.d(lVar.a(), new uw2.g(hVar, vaVar), false);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareViewHolder", "johnjh isexposed", null);
            }
            i16 = 8;
        }
        if (g0Var.f181186g == 1) {
            waVar.f192952d.setVisibility(0);
        } else {
            waVar.f192952d.setVisibility(i16);
        }
        if (x1.b(i8Var, i8Var.I0())) {
            bitmapE0 = null;
        } else {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            bitmapE0 = com.tencent.mm.modelimage.c2.ya().e0(i8Var, i8Var.I0(), is4.a.g(cVar.g()), false);
        }
        if (bitmapE0 == null || bitmapE0.isRecycled()) {
            waVar.f192951c.setImageResource(R.color.f35653i1);
        } else {
            waVar.f192951c.setImageBitmap(bitmapE0);
        }
        waVar.clickArea.setTag(new gt(i8Var, cVar.B(), waVar, null));
        waVar.clickArea.setOnClickListener(a0Var.s(cVar));
        waVar.clickArea.setOnLongClickListener(a0Var.q(cVar));
        waVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
    }
}
