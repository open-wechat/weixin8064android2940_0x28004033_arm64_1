package tw4;

import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes14.dex */
public class n8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o8 f367737d;

    public n8(o8 o8Var) {
        this.f367737d = o8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o8 o8Var = this.f367737d;
        o8Var.f367749c.f186011d.getImageMatrix().getValues(o8Var.f367748b);
        float f16 = o8Var.f367748b[5];
        float scale = o8Var.f367749c.f186011d.getScale() * o8Var.f367749c.f186011d.getImageHeight();
        MMViewPager mMViewPager = o8Var.f367749c;
        int i16 = mMViewPager.f186016i;
        float f17 = (scale < ((float) i16) ? (i16 / 2.0f) - (scale / 2.0f) : 0.0f) - f16;
        f0 f0Var = mMViewPager.f186011d;
        if (f0Var instanceof WxImageView) {
            f17 = -((WxImageView) f0Var).getTranslationY();
        }
        if (f17 < 0.0f && Math.abs(f17) > 5.0f) {
            f17 = (-((float) (Math.abs(f17) - Math.pow(Math.sqrt(Math.abs(f17)) - 1.0d, 2.0d)))) * 2.0f;
        } else {
            o8Var.f367889a = true;
        }
        o8Var.f367749c.f186011d.c(0.0f, f17);
        f0 f0Var2 = o8Var.f367749c.f186011d;
        if (f0Var2 instanceof WxImageView) {
            ((WxImageView) f0Var2).y(0.0f, f17);
        }
    }
}
