package ik1;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.List;
import jk1.e;
import kotlin.jvm.internal.o;
import wq4.nj;
import wu0.f;

/* loaded from: classes3.dex */
public final class b extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f44323kw;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        e item = (e) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) holder.itemView.findViewById(R.id.f40117am1);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.alz);
        nj njVar = item.f280497d;
        String str = njVar.f405689f;
        if (str != null) {
            mMNeat7extView.b(str);
        }
        textView.setText(njVar.f405690g);
        FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(R.id.f40116am0);
        if (njVar.f405693m == 10) {
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        frameLayout.removeAllViews();
        int i18 = njVar.f405693m;
        Context context = holder.f20431e;
        if (i18 == 7) {
            ImageView imageView = new ImageView(context);
            imageView.setBackgroundColor(is4.a.d(context, R.color.f35333d));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(is4.a.b(context, 40), is4.a.b(context, 40));
            layoutParams.gravity = 17;
            yi1.e.h(yi1.e.f437041a, imageView, is4.a.b(context, 20), false, false, 12, null);
            frameLayout.addView(imageView, layoutParams);
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.raw.biz_voice_playing_icon_black_inner3);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(is4.a.b(context, 20), is4.a.b(context, 20));
            layoutParams2.gravity = 17;
            frameLayout.addView(imageView2, layoutParams2);
            return;
        }
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        yi1.e.h(yi1.e.f437041a, imageView3, is4.a.b(context, 2), false, false, 12, null);
        frameLayout.addView(imageView3, new FrameLayout.LayoutParams(-1, -1));
        f fVar = new f();
        fVar.f417296q = R.color.f35701jf;
        fVar.f417282c = true;
        fVar.f417280a = true;
        fVar.C = "bizRecentReading";
        vu0.a.b().h(njVar.f405687d, imageView3, fVar.a());
        int i19 = njVar.f405693m;
        if (i19 == 5) {
            ImageView imageView4 = new ImageView(context);
            imageView4.setImageResource(R.drawable.bxo);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(is4.a.b(context, 24), is4.a.b(context, 24));
            layoutParams3.gravity = 17;
            frameLayout.addView(imageView4, layoutParams3);
            return;
        }
        if (i19 == 8) {
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.raw.biz_timeline_pic_1_1);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(is4.a.b(context, 16), is4.a.b(context, 16));
            layoutParams4.gravity = 8388693;
            layoutParams4.setMargins(0, 0, is4.a.b(context, 2), is4.a.b(context, 2));
            frameLayout.addView(imageView5, layoutParams4);
        }
    }
}
