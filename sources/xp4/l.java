package xp4;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f426023d;

    public l(o oVar) {
        this.f426023d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f426023d;
        ImageView imageView = (ImageView) oVar.f426073q.getContentView().findViewById(R.id.c_m);
        if (imageView != null) {
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String strH1 = oVar.f426075s.h1();
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(strH1);
            if (bitmapA != null && oVar.f426075s.o2()) {
                bitmapA = com.tencent.mm.sdk.platformtools.x.o0(bitmapA, false, bitmapA.getWidth() / 2);
            }
            if (bitmapA == null || bitmapA.isRecycled()) {
                return;
            }
            imageView.setImageBitmap(bitmapA);
            imageView.setVisibility(0);
        }
    }
}
