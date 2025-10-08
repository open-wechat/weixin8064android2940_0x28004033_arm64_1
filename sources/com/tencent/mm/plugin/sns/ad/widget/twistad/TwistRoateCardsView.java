package com.tencent.mm.plugin.sns.ad.widget.twistad;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import aw3.a0;
import aw3.b0;
import aw3.f0;
import aw3.y;
import bv3.z;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.wxmm.v2helper;
import is4.a;
import java.util.HashMap;
import mx3.t0;

/* loaded from: classes4.dex */
public class TwistRoateCardsView extends FrameLayout {

    /* renamed from: y, reason: collision with root package name */
    public static final HashMap f154163y = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public Context f154164d;

    /* renamed from: e, reason: collision with root package name */
    public int f154165e;

    /* renamed from: f, reason: collision with root package name */
    public int f154166f;

    /* renamed from: g, reason: collision with root package name */
    public int f154167g;

    /* renamed from: h, reason: collision with root package name */
    public int f154168h;

    /* renamed from: i, reason: collision with root package name */
    public int f154169i;

    /* renamed from: m, reason: collision with root package name */
    public int f154170m;

    /* renamed from: n, reason: collision with root package name */
    public int f154171n;

    /* renamed from: o, reason: collision with root package name */
    public float f154172o;

    /* renamed from: p, reason: collision with root package name */
    public float f154173p;

    /* renamed from: q, reason: collision with root package name */
    public View f154174q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f154175r;

    /* renamed from: s, reason: collision with root package name */
    public int f154176s;

    /* renamed from: t, reason: collision with root package name */
    public String f154177t;

    /* renamed from: u, reason: collision with root package name */
    public int f154178u;

    /* renamed from: v, reason: collision with root package name */
    public final ViewOutlineProvider f154179v;

    /* renamed from: w, reason: collision with root package name */
    public int f154180w;

    /* renamed from: x, reason: collision with root package name */
    public f0 f154181x;

    public TwistRoateCardsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f154165e = 0;
        this.f154166f = 0;
        this.f154172o = 0.0f;
        this.f154173p = 1.0f;
        this.f154175r = false;
        this.f154179v = new y(this);
        this.f154180w = 0;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        this.f154164d = context;
        this.f154170m = a.b(context, 14);
        this.f154171n = a.b(this.f154164d, 8);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
    }

    public static /* synthetic */ f0 a(TwistRoateCardsView twistRoateCardsView) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        f0 f0Var = twistRoateCardsView.f154181x;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        return f0Var;
    }

    public void b(int i16, int i17, boolean z16, String str, int i18) {
        HashMap map;
        Bitmap bitmap;
        Bitmap bitmapH;
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        m2.j("TwistRoateCardsView", "initData, defBgColor=" + i18 + ", imgUrl=" + str + ", isClockwise=" + z16, null);
        this.f154177t = str;
        this.f154178u = i18;
        if (i16 <= 0 || i17 <= 0) {
            m2.e("TwistRoateCardsView", "initData, size is 0, w=" + i16 + ", h=" + i17, null);
            this.f154168h = a.b(this.f154164d, TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP);
            this.f154169i = a.b(this.f154164d, 375);
        } else {
            this.f154168h = (int) (i16 * 0.75f);
            this.f154169i = (int) (i17 * 0.75f);
        }
        this.f154167g = a.b(this.f154164d, 200) + (this.f154169i / 2);
        this.f154175r = z16;
        if (z16) {
            this.f154176s = 3;
        } else {
            this.f154176s = 9;
        }
        removeAllViews();
        SnsMethodCalculate.markStartTimeMs("addCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        for (int i19 = 0; i19 < 12; i19++) {
            SnsMethodCalculate.markStartTimeMs("getCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            ImageView imageView = new ImageView(this.f154164d);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f154168h, this.f154169i);
            int i26 = this.f154170m;
            layoutParams.setMargins(i26, i26, i26, i26);
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
            imageView.setClipToOutline(true);
            imageView.setOutlineProvider(this.f154179v);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setBackgroundColor(this.f154178u);
            String str2 = this.f154177t;
            int i27 = this.f154168h;
            int i28 = this.f154169i;
            SnsMethodCalculate.markStartTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            if (TextUtils.isEmpty(str2)) {
                SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            } else {
                try {
                    map = f154163y;
                    bitmap = (Bitmap) map.get(str2);
                } catch (Throwable th6) {
                    m2.e("TwistRoateCardsView", "setCardBackgroundImg, exp=" + th6.toString(), null);
                }
                if (bitmap != null) {
                    m2.j("TwistRoateCardsView", "setCardBackgroundImg, hit memCache", null);
                    imageView.setImageBitmap(bitmap);
                    SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
                } else {
                    String strL = t0.l("adId", str2);
                    if (!w6.k(strL) || (bitmapH = x.H(strL, i27, i28)) == null || bitmapH.isRecycled()) {
                        m2.j("TwistRoateCardsView", "setCardBackgroundImg, download img", null);
                        z.c(str2, imageView);
                        SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
                    } else {
                        m2.j("TwistRoateCardsView", "setCardBackgroundImg, hit diskCache", null);
                        imageView.setImageBitmap(bitmapH);
                        map.put(str2, bitmapH);
                        SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
                    }
                }
            }
            FrameLayout frameLayout = new FrameLayout(this.f154164d);
            frameLayout.addView(imageView);
            frameLayout.setBackgroundResource(R.drawable.brp);
            int i29 = this.f154168h;
            int i36 = this.f154170m * 2;
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(i29 + i36, this.f154169i + i36));
            SnsMethodCalculate.markEndTimeMs("getCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            addView(frameLayout);
        }
        SnsMethodCalculate.markEndTimeMs("addCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        this.f154180w = 0;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(1500L);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f154175r ? -180.0f : 180.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(1500L);
        valueAnimatorOfFloat.addUpdateListener(new aw3.z(this));
        valueAnimatorOfFloat.addListener(new a0(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3f, 1.0f);
        valueAnimatorOfFloat2.setDuration(1500L);
        valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new b0(this));
        valueAnimatorOfFloat.start();
        valueAnimatorOfFloat2.start();
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        canvas.save();
        canvas.rotate(this.f154172o, this.f154165e, this.f154166f);
        float f16 = this.f154173p;
        canvas.scale(f16, f16, this.f154165e, this.f154166f);
        super.dispatchDraw(canvas);
        canvas.restore();
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int iCos;
        int iSin;
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        if (getWidth() > 0 && getHeight() > 0) {
            this.f154165e = getWidth() / 2;
            this.f154166f = getHeight() + a.b(this.f154164d, 40);
            SnsMethodCalculate.markStartTimeMs("doLayout", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            if (getChildCount() != 12) {
                SnsMethodCalculate.markEndTimeMs("doLayout", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            } else {
                for (int i26 = 0; i26 < 12; i26++) {
                    View childAt = getChildAt(i26);
                    if (this.f154175r) {
                        double d16 = i26 * 0.5235987755982988d;
                        iCos = (int) (this.f154167g * Math.cos(d16));
                        iSin = (int) (this.f154167g * Math.sin(d16));
                        childAt.setRotation(90 - ((i26 * v2helper.VOIP_ENC_HEIGHT_LV1) / 12));
                    } else {
                        double d17 = (-i26) * 0.5235987755982988d;
                        iCos = (int) (this.f154167g * Math.cos(d17));
                        iSin = (int) (this.f154167g * Math.sin(d17));
                        childAt.setRotation(((i26 * v2helper.VOIP_ENC_HEIGHT_LV1) / 12) + 90);
                    }
                    int i27 = this.f154165e + iCos;
                    int i28 = this.f154166f - iSin;
                    int i29 = this.f154168h;
                    int i36 = this.f154170m * 2;
                    int i37 = (i29 + i36) / 2;
                    int i38 = (this.f154169i + i36) / 2;
                    childAt.layout(i27 - i37, i28 - i38, i27 + i37, i28 + i38);
                }
                SnsMethodCalculate.markEndTimeMs("doLayout", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
    }

    public void setAnimCardView(View view) {
        SnsMethodCalculate.markStartTimeMs("setAnimCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        this.f154174q = view;
        SnsMethodCalculate.markEndTimeMs("setAnimCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
    }

    public void setOnCardAnimListener(f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("setOnCardAnimListener", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        this.f154181x = f0Var;
        SnsMethodCalculate.markEndTimeMs("setOnCardAnimListener", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
    }
}
