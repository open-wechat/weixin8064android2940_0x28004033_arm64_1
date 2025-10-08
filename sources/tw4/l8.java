package tw4;

import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes14.dex */
public class l8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m8 f367721d;

    public l8(m8 m8Var) {
        this.f367721d = m8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m8 m8Var = this.f367721d;
        m8Var.f367729c.f186011d.getImageMatrix().getValues(m8Var.f367728b);
        float scale = m8Var.f367729c.f186011d.getScale() * m8Var.f367729c.f186011d.getImageWidth();
        float f16 = m8Var.f367728b[2] + scale;
        MMViewPager mMViewPager = m8Var.f367729c;
        int i16 = mMViewPager.f186015h;
        float f17 = i16;
        if (scale < i16) {
            f17 = (i16 / 2.0f) + (scale / 2.0f);
        }
        float fAbs = f17 - f16;
        f0 f0Var = mMViewPager.f186011d;
        if (f0Var instanceof WxImageView) {
            fAbs = -((WxImageView) f0Var).getTranslationX();
        }
        if (fAbs <= 0.0f) {
            m8Var.f367889a = true;
            f0 f0Var2 = m8Var.f367729c.f186011d;
            if (f0Var2 instanceof WxImageView) {
                ((WxImageView) f0Var2).setDrawFullSampleSizeBitmap(false);
            }
        } else if (Math.abs(fAbs) <= 5.0f) {
            m8Var.f367889a = true;
            f0 f0Var3 = m8Var.f367729c.f186011d;
            if (f0Var3 instanceof WxImageView) {
                ((WxImageView) f0Var3).setDrawFullSampleSizeBitmap(false);
            }
        } else {
            fAbs = ((float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d))) * 2.0f;
        }
        m8Var.f367729c.f186011d.c(fAbs, 0.0f);
        f0 f0Var4 = m8Var.f367729c.f186011d;
        if (f0Var4 instanceof WxImageView) {
            ((WxImageView) f0Var4).y(fAbs, 0.0f);
        }
    }
}
