package com.tencent.mm.plugin.sns.ad.widget.anim;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lv3.a;
import ph5.c0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/anim/EdgeAlphaFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class EdgeAlphaFrameLayout extends FrameLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f153708v = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f153709d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f153710e;

    /* renamed from: f, reason: collision with root package name */
    public float f153711f;

    /* renamed from: g, reason: collision with root package name */
    public float f153712g;

    /* renamed from: h, reason: collision with root package name */
    public float f153713h;

    /* renamed from: i, reason: collision with root package name */
    public float f153714i;

    /* renamed from: m, reason: collision with root package name */
    public float f153715m;

    /* renamed from: n, reason: collision with root package name */
    public float f153716n;

    /* renamed from: o, reason: collision with root package name */
    public float f153717o;

    /* renamed from: p, reason: collision with root package name */
    public float f153718p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f153719q;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f153720r;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f153721s;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f153722t;

    /* renamed from: u, reason: collision with root package name */
    public final Paint f153723u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeAlphaFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f153709d = new int[]{Color.parseColor("#fff7f7f7"), Color.parseColor("#00f7f7f7")};
        this.f153710e = new float[]{0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.f153719q = paint;
        Paint paint2 = new Paint(1);
        this.f153720r = paint2;
        Paint paint3 = new Paint(1);
        this.f153721s = paint3;
        Paint paint4 = new Paint(1);
        this.f153722t = paint4;
        List<Paint> listK = c0.k(paint, paint2, paint3, paint4);
        this.f153723u = new Paint(1);
        for (Paint paint5 : listK) {
            paint5.setStyle(Paint.Style.FILL);
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        this.f153723u.setColor(-1);
        this.f153723u.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        addOnLayoutChangeListener(new a(this));
    }

    public final void a(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29) {
        SnsMethodCalculate.markStartTimeMs("setAlphaRect", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        int width = getWidth();
        int height = getHeight();
        this.f153711f = f16;
        this.f153712g = f17;
        this.f153713h = f18;
        this.f153714i = f19;
        this.f153715m = f26;
        this.f153716n = f27;
        this.f153717o = f28;
        this.f153718p = f29;
        this.f153719q.setShader(new LinearGradient(f16, 0.0f, f16 + f17, 0.0f, this.f153709d, this.f153710e, Shader.TileMode.CLAMP));
        float f36 = width - f26;
        this.f153720r.setShader(new LinearGradient(f36, 0.0f, f36 - f27, 0.0f, this.f153709d, this.f153710e, Shader.TileMode.CLAMP));
        this.f153721s.setShader(new LinearGradient(0.0f, f18, 0.0f, f18 + f19, this.f153709d, this.f153710e, Shader.TileMode.CLAMP));
        float f37 = height - f28;
        this.f153722t.setShader(new LinearGradient(0.0f, f37, 0.0f, f37 - f29, this.f153709d, this.f153710e, Shader.TileMode.CLAMP));
        SnsMethodCalculate.markEndTimeMs("setAlphaRect", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        SnsMethodCalculate.markStartTimeMs("drawChild", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        o.g(canvas, "canvas");
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        canvas.drawRect(0.0f, 0.0f, this.f153711f, getHeight(), this.f153723u);
        float f16 = this.f153711f;
        canvas.drawRect(f16, 0.0f, f16 + this.f153712g, getHeight(), this.f153719q);
        canvas.drawRect(getWidth() - this.f153715m, 0.0f, getWidth(), getHeight(), this.f153723u);
        canvas.drawRect((getWidth() - this.f153715m) - this.f153716n, 0.0f, getWidth() - this.f153715m, getHeight(), this.f153720r);
        canvas.drawRect(0.0f, 0.0f, getWidth(), this.f153713h, this.f153723u);
        canvas.drawRect(0.0f, this.f153713h, getWidth(), this.f153714i + this.f153713h, this.f153721s);
        canvas.drawRect(0.0f, getHeight() - this.f153717o, getWidth(), getHeight(), this.f153723u);
        canvas.drawRect(0.0f, (getHeight() - this.f153717o) - this.f153718p, getWidth(), getHeight() - this.f153717o, this.f153722t);
        canvas.restoreToCount(iSaveLayer);
        SnsMethodCalculate.markEndTimeMs("drawChild", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        return zDrawChild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeAlphaFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f153709d = new int[]{Color.parseColor("#fff7f7f7"), Color.parseColor("#00f7f7f7")};
        this.f153710e = new float[]{0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.f153719q = paint;
        Paint paint2 = new Paint(1);
        this.f153720r = paint2;
        Paint paint3 = new Paint(1);
        this.f153721s = paint3;
        Paint paint4 = new Paint(1);
        this.f153722t = paint4;
        List<Paint> listK = c0.k(paint, paint2, paint3, paint4);
        this.f153723u = new Paint(1);
        for (Paint paint5 : listK) {
            paint5.setStyle(Paint.Style.FILL);
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        this.f153723u.setColor(-1);
        this.f153723u.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        addOnLayoutChangeListener(new a(this));
    }
}
