package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.widget.ImageView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import gf5.f7;
import java.util.LinkedList;
import wq4.af0;

/* loaded from: classes9.dex */
public final class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e4 f92511d;

    /* renamed from: e */
    public final /* synthetic */ f7 f92512e;

    public b4(e4 e4Var, f7 f7Var) {
        this.f92511d = e4Var;
        this.f92512e = f7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e4 e4Var = this.f92511d;
        e4Var.f92548u.removeAllViews();
        f7 f7Var = this.f92512e;
        LinkedList linkedList = f7Var.G;
        kotlin.jvm.internal.o.d(linkedList);
        int size = linkedList.size();
        if (size != 0) {
            FlexboxLayout flexboxLayout = e4Var.f92548u;
            float width = (flexboxLayout.getWidth() + 32.0f) / 96.0f;
            double d16 = width;
            float fMin = Math.min(size, Math.max(((double) Math.abs(width - ((float) Math.floor(d16)))) > 0.5d ? ((float) Math.floor(d16)) + 1 : (float) Math.floor(d16), 4));
            float fFloor = (float) Math.floor((r5 - ((fMin - 1) * 32.0f)) / fMin);
            int i16 = (int) fMin;
            for (int i17 = 0; i17 < i16; i17++) {
                af0 af0Var = (af0) linkedList.get(i17);
                ImageView imageView = new ImageView(e4Var.f92534d.getContext());
                int i18 = (int) fFloor;
                imageView.setLayoutParams(new FlexboxLayout.LayoutParams(i18, i18));
                Context context = e4Var.f92535e;
                imageView.setBackground(context.getDrawable(R.drawable.emoji_store_designer_pack_list_item_for_finder_image_background));
                if (ru1.k.b(f7Var.f239852d)) {
                    vu0.a.b().g("", imageView);
                    imageView.setImageResource(R.drawable.icon_002_cover);
                } else {
                    vu0.a aVarB = vu0.a.b();
                    String str = af0Var.f394715f;
                    aVarB.h(str, imageView, cu1.f.b(af0Var.f394719m, str));
                }
                imageView.setBackground(context.getDrawable(R.drawable.emoji_store_designer_pack_list_item_for_finder_image_background));
                imageView.setOnClickListener(new a4(e4Var, af0Var));
                flexboxLayout.addView(imageView);
            }
        }
    }
}
