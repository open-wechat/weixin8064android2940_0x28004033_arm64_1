package tw4;

import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes14.dex */
public class h8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f367677d;

    public h8(i8 i8Var) {
        this.f367677d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        float f16;
        float f17;
        float f18;
        i8 i8Var = this.f367677d;
        i8Var.f367685c.f186011d.getImageMatrix().getValues(i8Var.f367684b);
        float scale = i8Var.f367685c.f186011d.getScale() * i8Var.f367685c.f186011d.getImageWidth();
        float scale2 = i8Var.f367685c.f186011d.getScale() * i8Var.f367685c.f186011d.getImageHeight();
        float[] fArr = i8Var.f367684b;
        float f19 = fArr[2];
        float f26 = fArr[5];
        float f27 = f19 + scale;
        float f28 = f26 + scale2;
        MMViewPager mMViewPager = i8Var.f367685c;
        int i16 = mMViewPager.f186016i;
        float f29 = i16;
        int i17 = mMViewPager.f186015h;
        float f36 = i17;
        if (scale2 < i16) {
            float f37 = scale2 / 2.0f;
            f17 = (i16 / 2.0f) - f37;
            f16 = f37 + (i16 / 2.0f);
        } else {
            f16 = f29;
            f17 = 0.0f;
        }
        float fAbs = f17 - f26;
        float f38 = f16 - f28;
        if (fAbs >= 0.0f) {
            fAbs = f38 > 0.0f ? f38 : 0.0f;
        }
        if (scale < i17) {
            float f39 = scale / 2.0f;
            f18 = (i17 / 2.0f) - f39;
            f36 = (i17 / 2.0f) + f39;
        } else {
            f18 = 0.0f;
        }
        float fAbs2 = f18 - f19;
        float f46 = f36 - f27;
        if (fAbs2 >= 0.0f) {
            fAbs2 = f46 > 0.0f ? f46 : 0.0f;
        }
        f0 f0Var = mMViewPager.f186011d;
        if (f0Var instanceof WxImageView) {
            fAbs2 = ((WxImageView) f0Var).getTranslationX();
            fAbs = ((WxImageView) i8Var.f367685c.f186011d).getTranslationY();
        }
        if (Math.abs(fAbs2) > 5.0f || Math.abs(fAbs) > 5.0f) {
            fAbs2 = (fAbs2 >= 0.0f ? (float) (Math.abs(fAbs2) - Math.pow(Math.sqrt(Math.abs(fAbs2)) - 1.0d, 2.0d)) : -((float) (Math.abs(fAbs2) - Math.pow(Math.sqrt(Math.abs(fAbs2)) - 1.0d, 2.0d)))) * 2.0f;
            fAbs = (fAbs >= 0.0f ? (float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d)) : -((float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d)))) * 2.0f;
        } else {
            i8Var.f367889a = true;
            f0 f0Var2 = i8Var.f367685c.f186011d;
            if (f0Var2 instanceof WxImageView) {
                ((WxImageView) f0Var2).setDrawFullSampleSizeBitmap(false);
            }
        }
        i8Var.f367685c.f186011d.c(fAbs2, fAbs);
        f0 f0Var3 = i8Var.f367685c.f186011d;
        if (f0Var3 instanceof WxImageView) {
            ((WxImageView) f0Var3).y(-fAbs2, -fAbs);
        }
    }
}
