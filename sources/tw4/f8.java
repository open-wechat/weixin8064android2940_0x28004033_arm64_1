package tw4;

import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes14.dex */
public class f8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g8 f367622d;

    public f8(g8 g8Var) {
        this.f367622d = g8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g8 g8Var = this.f367622d;
        g8Var.f367642c.f186011d.getImageMatrix().getValues(g8Var.f367641b);
        float scale = g8Var.f367642c.f186011d.getScale() * g8Var.f367642c.f186011d.getImageHeight();
        float f16 = g8Var.f367641b[5] + scale;
        MMViewPager mMViewPager = g8Var.f367642c;
        int i16 = mMViewPager.f186016i;
        float f17 = i16;
        if (scale < i16) {
            f17 = (i16 / 2.0f) + (scale / 2.0f);
        }
        float fAbs = f17 - f16;
        f0 f0Var = mMViewPager.f186011d;
        if (f0Var instanceof WxImageView) {
            fAbs = -((WxImageView) f0Var).getTranslationY();
        }
        if (fAbs > 0.0f && Math.abs(fAbs) > 5.0f) {
            fAbs = ((float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d))) * 2.0f;
        } else {
            g8Var.f367889a = true;
        }
        g8Var.f367642c.f186011d.c(0.0f, fAbs);
        f0 f0Var2 = g8Var.f367642c.f186011d;
        if (f0Var2 instanceof WxImageView) {
            ((WxImageView) f0Var2).y(0.0f, fAbs);
        }
    }
}
