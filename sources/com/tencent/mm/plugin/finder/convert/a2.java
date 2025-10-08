package com.tencent.mm.plugin.finder.convert;

import android.widget.ImageView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.af0;

/* loaded from: classes9.dex */
public final class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexboxLayout f97333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.m0 f97334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97335f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2 f97336g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f97337h;

    public a2(FlexboxLayout flexboxLayout, sf2.m0 m0Var, c75.s0 s0Var, c2 c2Var, String str) {
        this.f97333d = flexboxLayout;
        this.f97334e = m0Var;
        this.f97335f = s0Var;
        this.f97336g = c2Var;
        this.f97337h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlexboxLayout flexboxLayout = this.f97333d;
        flexboxLayout.removeAllViews();
        LinkedList linkedList = this.f97334e.f355462d.G;
        kotlin.jvm.internal.o.d(linkedList);
        int size = linkedList.size();
        if (size != 0) {
            float width = (flexboxLayout.getWidth() + 32.0f) / 96.0f;
            double d16 = width;
            float fMin = Math.min(size, Math.max(((double) Math.abs(width - ((float) Math.floor(d16)))) > 0.5d ? ((float) Math.floor(d16)) + 1 : (float) Math.floor(d16), 4));
            float fFloor = (float) Math.floor((r3 - ((fMin - 1) * 32.0f)) / fMin);
            int i16 = (int) fMin;
            for (int i17 = 0; i17 < i16; i17++) {
                af0 af0Var = (af0) linkedList.get(i17);
                c75.s0 s0Var = this.f97335f;
                ImageView imageView = new ImageView(s0Var.f20431e);
                int i18 = (int) fFloor;
                imageView.setLayoutParams(new FlexboxLayout.LayoutParams(i18, i18));
                vu0.a aVarB = vu0.a.b();
                String str = af0Var.f394715f;
                com.tencent.mm.feature.emoji.api.u5 u5Var = (com.tencent.mm.feature.emoji.api.u5) bv4.n0.c(com.tencent.mm.feature.emoji.api.u5.class);
                String str2 = af0Var.f394719m;
                String str3 = af0Var.f394715f;
                ((com.tencent.mm.feature.emoji.i0) u5Var).getClass();
                aVarB.h(str, imageView, cu1.f.b(str2, str3));
                imageView.setBackground(s0Var.f20431e.getDrawable(R.drawable.emoji_store_designer_pack_list_item_for_finder_image_background));
                imageView.setOnClickListener(new z1(s0Var, af0Var, this.f97336g, this.f97337h));
                flexboxLayout.addView(imageView);
            }
        }
    }
}
