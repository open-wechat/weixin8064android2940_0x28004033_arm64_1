package ot1;

import android.widget.ImageView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import gf5.f7;
import java.util.LinkedList;
import wq4.af0;

/* loaded from: classes9.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f322302d;

    /* renamed from: e */
    public final /* synthetic */ f7 f322303e;

    public u(x xVar, f7 f7Var) {
        this.f322302d = xVar;
        this.f322303e = f7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f322302d;
        xVar.f322317r.removeAllViews();
        LinkedList linkedList = this.f322303e.G;
        kotlin.jvm.internal.o.d(linkedList);
        int size = linkedList.size();
        if (size != 0) {
            float width = (xVar.f322317r.getWidth() + 32.0f) / 96.0f;
            double d16 = width;
            float fMin = Math.min(size, Math.max(((double) Math.abs(width - ((float) Math.floor(d16)))) > 0.5d ? ((float) Math.floor(d16)) + 1 : (float) Math.floor(d16), 4));
            float fFloor = (float) Math.floor((r3 - ((fMin - 1) * 32.0f)) / fMin);
            int i16 = (int) fMin;
            for (int i17 = 0; i17 < i16; i17++) {
                af0 af0Var = (af0) linkedList.get(i17);
                ImageView imageView = new ImageView(xVar.f322308f);
                int i18 = (int) fFloor;
                imageView.setLayoutParams(new FlexboxLayout.LayoutParams(i18, i18));
                vu0.a aVarB = vu0.a.b();
                String str = af0Var.f394715f;
                aVarB.h(str, imageView, cu1.f.b(af0Var.f394719m, str));
                imageView.setBackground(xVar.f322308f.getDrawable(R.drawable.emoji_store_designer_pack_list_item_for_finder_image_background));
                imageView.setOnClickListener(new t(xVar, af0Var));
                xVar.f322317r.addView(imageView);
            }
        }
    }
}
