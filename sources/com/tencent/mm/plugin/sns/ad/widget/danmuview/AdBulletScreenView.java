package com.tencent.mm.plugin.sns.ad.widget.danmuview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ov3.d;
import ov3.f;
import pw3.l0;
import uq3.c;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenView;", "Landroid/widget/FrameLayout;", "Luq3/c;", "bulletInfo", "Loh5/f0;", "setBulletScreenInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ov3/d", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AdBulletScreenView extends FrameLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f153757t = 0;

    /* renamed from: d, reason: collision with root package name */
    public c f153758d;

    /* renamed from: e, reason: collision with root package name */
    public AdBulletScreenRecyclerView f153759e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f153760f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f153761g;

    /* renamed from: h, reason: collision with root package name */
    public final int f153762h;

    /* renamed from: i, reason: collision with root package name */
    public final int f153763i;

    /* renamed from: m, reason: collision with root package name */
    public final int f153764m;

    /* renamed from: n, reason: collision with root package name */
    public final f f153765n;

    /* renamed from: o, reason: collision with root package name */
    public final GradientDrawable f153766o;

    /* renamed from: p, reason: collision with root package name */
    public final GradientDrawable f153767p;

    /* renamed from: q, reason: collision with root package name */
    public Bitmap f153768q;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f153769r;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f153770s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdBulletScreenView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final Bitmap a(Drawable drawable, int i16) {
        SnsMethodCalculate.markStartTimeMs("getDrawableBitmap", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        try {
            drawable.setBounds(0, 0, getWidth(), i16);
            int width = getWidth();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenView", "getDrawableBitmap", "(Landroid/graphics/drawable/Drawable;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenView", "getDrawableBitmap", "(Landroid/graphics/drawable/Drawable;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            drawable.draw(new Canvas(bitmapCreateBitmap));
            SnsMethodCalculate.markEndTimeMs("getDrawableBitmap", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
            return bitmapCreateBitmap;
        } catch (Throwable th6) {
            m2.e("AdBulletScreenView", "getDrawableBitmap, exp=", th6);
            SnsMethodCalculate.markEndTimeMs("getDrawableBitmap", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        o.g(canvas, "canvas");
        try {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            super.dispatchDraw(canvas);
            if (getHeight() != 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if ((layoutParams != null && getHeight() == layoutParams.height) && (this.f153768q == null || this.f153769r == null)) {
                    m2.j("AdBulletScreenView", "init mask bitmap", null);
                    this.f153768q = a(this.f153766o, (int) (getHeight() * 0.12f));
                    this.f153769r = a(this.f153767p, (int) (getHeight() * 0.36f));
                }
            }
            Bitmap bitmap = this.f153768q;
            Paint paint = this.f153770s;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            }
            Bitmap bitmap2 = this.f153768q;
            float height = bitmap2 != null ? bitmap2.getHeight() : 0;
            Bitmap bitmap3 = this.f153769r;
            if (bitmap3 != null) {
                canvas.drawBitmap(bitmap3, 0.0f, height, paint);
            }
            canvas.restoreToCount(iSaveLayer);
        } catch (Throwable th6) {
            m2.e("AdBulletScreenView", "dispatchDraw, exp=", th6);
        }
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        super.onDetachedFromWindow();
        m2.j("AdBulletScreenView", "onDetachedFromWindow", null);
        SnsMethodCalculate.markStartTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        m2.j("AdBulletScreenView", "stopAnim", null);
        this.f153761g = false;
        this.f153760f = true;
        this.f153765n.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
    }

    public final void setBulletScreenInfo(c bulletInfo) {
        SnsMethodCalculate.markStartTimeMs("setBulletScreenInfo", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        o.g(bulletInfo, "bulletInfo");
        this.f153758d = bulletInfo;
        int iA = bulletInfo.a();
        int i16 = this.f153762h;
        int i17 = this.f153764m;
        int i18 = (iA * (i16 + i17)) - i17;
        m2.j("AdBulletScreenView", "setBulletScreenInfo, vH=" + i18 + ", laoutParams.h=" + getLayoutParams().height, null);
        if (getLayoutParams().height != i18) {
            getLayoutParams().height = i18;
            this.f153768q = null;
            this.f153769r = null;
            requestLayout();
        }
        SnsMethodCalculate.markStartTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        m2.j("AdBulletScreenView", "stopAnim", null);
        this.f153761g = false;
        this.f153760f = true;
        this.f153765n.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        AdBulletScreenRecyclerView adBulletScreenRecyclerView = this.f153759e;
        if (adBulletScreenRecyclerView != null) {
            adBulletScreenRecyclerView.setAdapter(new d(bulletInfo, i16, this.f153763i, i17));
        }
        SnsMethodCalculate.markEndTimeMs("setBulletScreenInfo", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBulletScreenView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f153762h = l0.r(25);
        this.f153763i = l0.r(100);
        this.f153764m = l0.r(3);
        this.f153765n = new f(this, Looper.getMainLooper());
        this.f153766o = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#00FFFFFF")});
        this.f153767p = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#FFFFFFFF")});
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f153770s = paint;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        AdBulletScreenRecyclerView adBulletScreenRecyclerView = new AdBulletScreenRecyclerView(context, null);
        adBulletScreenRecyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        this.f153759e = adBulletScreenRecyclerView;
        addView(adBulletScreenRecyclerView, new ViewGroup.LayoutParams(-1, -1));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
    }
}
