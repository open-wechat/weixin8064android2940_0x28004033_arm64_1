package tw4;

import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes14.dex */
public class j8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k8 f367699d;

    public j8(k8 k8Var) {
        this.f367699d = k8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k8 k8Var = this.f367699d;
        k8Var.f367711c.f186011d.getImageMatrix().getValues(k8Var.f367710b);
        float f16 = k8Var.f367710b[2];
        float scale = k8Var.f367711c.f186011d.getScale() * k8Var.f367711c.f186011d.getImageWidth();
        MMViewPager mMViewPager = k8Var.f367711c;
        int i16 = mMViewPager.f186015h;
        float f17 = (scale < ((float) i16) ? (i16 / 2.0f) - (scale / 2.0f) : 0.0f) - f16;
        f0 f0Var = mMViewPager.f186011d;
        if (f0Var instanceof WxImageView) {
            f17 = -((WxImageView) f0Var).getTranslationX();
        }
        if (f17 >= 0.0f) {
            k8Var.f367889a = true;
            f0 f0Var2 = k8Var.f367711c.f186011d;
            if (f0Var2 instanceof WxImageView) {
                ((WxImageView) f0Var2).setDrawFullSampleSizeBitmap(false);
            }
        } else if (Math.abs(f17) <= 5.0f) {
            k8Var.f367889a = true;
            f0 f0Var3 = k8Var.f367711c.f186011d;
            if (f0Var3 instanceof WxImageView) {
                ((WxImageView) f0Var3).setDrawFullSampleSizeBitmap(false);
            }
        } else {
            f17 = (-((float) (Math.abs(f17) - Math.pow(Math.sqrt(Math.abs(f17)) - 1.0d, 2.0d)))) * 2.0f;
        }
        k8Var.f367711c.f186011d.c(f17, 0.0f);
        f0 f0Var4 = k8Var.f367711c.f186011d;
        if (f0Var4 instanceof WxImageView) {
            ((WxImageView) f0Var4).y(f17, 0.0f);
        }
    }
}
