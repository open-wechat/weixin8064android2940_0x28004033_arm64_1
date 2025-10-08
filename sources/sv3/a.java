package sv3;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class a extends c {

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f359361f;

    public a(Context context, FrameLayout frameLayout, b bVar) {
        super(context, bVar);
        this.f359361f = frameLayout;
        b();
    }

    @Override // sv3.c
    public void a(Rect rect) {
        SnsMethodCalculate.markStartTimeMs("addNewSprite", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseAnimScene");
        ImageView imageView = new ImageView(this.f359372d);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int iAbs = Math.abs(rect.right - rect.left);
        int iAbs2 = Math.abs(rect.top - rect.bottom);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iAbs, iAbs2);
        layoutParams.leftMargin = rect.left;
        layoutParams.topMargin = rect.top;
        imageView.setImageBitmap(this.f359369a.f359362a);
        this.f359361f.addView(imageView, layoutParams);
        f(imageView, (iAbs / 2) + rect.left, rect.top + (iAbs2 / 2), iAbs, iAbs2);
        SnsMethodCalculate.markEndTimeMs("addNewSprite", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseAnimScene");
    }

    @Override // sv3.c
    public void c() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseAnimScene");
        synchronized (this) {
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseScene");
            this.f359373e.clear();
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseScene");
        }
        this.f359361f.removeAllViews();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseAnimScene");
    }

    public abstract void f(View view, int i16, int i17, int i18, int i19);
}
