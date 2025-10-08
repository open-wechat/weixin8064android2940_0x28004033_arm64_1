package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes13.dex */
public class VoicePrintVolumeMeter extends View {

    /* renamed from: s, reason: collision with root package name */
    public static int f166149s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f166150t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f166151u;

    /* renamed from: v, reason: collision with root package name */
    public static final float f166152v;

    /* renamed from: w, reason: collision with root package name */
    public static final float f166153w;

    /* renamed from: x, reason: collision with root package name */
    public static final float f166154x;

    /* renamed from: d, reason: collision with root package name */
    public Paint f166155d;

    /* renamed from: e, reason: collision with root package name */
    public Context f166156e;

    /* renamed from: f, reason: collision with root package name */
    public View f166157f;

    /* renamed from: g, reason: collision with root package name */
    public int f166158g;

    /* renamed from: h, reason: collision with root package name */
    public int f166159h;

    /* renamed from: i, reason: collision with root package name */
    public e4 f166160i;

    /* renamed from: m, reason: collision with root package name */
    public float f166161m;

    /* renamed from: n, reason: collision with root package name */
    public float f166162n;

    /* renamed from: o, reason: collision with root package name */
    public float f166163o;

    /* renamed from: p, reason: collision with root package name */
    public float f166164p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f166165q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f166166r;

    static {
        Color.rgb(240, 250, 235);
        f166149s = Color.rgb(210, 240, 200);
        f166150t = 100;
        f166151u = 20;
        f166152v = 2.0f;
        f166153w = 0.1f;
        f166154x = 0.05f;
    }

    public VoicePrintVolumeMeter(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f166158g = -1;
        this.f166159h = -1;
        this.f166160i = null;
        this.f166161m = 0.0f;
        this.f166162n = 0.0f;
        this.f166163o = 0.0f;
        this.f166164p = -1.0f;
        this.f166165q = true;
        this.f166166r = false;
        a(context);
    }

    public final void a(Context context) throws Resources.NotFoundException {
        this.f166156e = context;
        this.f166155d = new Paint();
        context.getResources().getColor(R.color.Brand_Alpha_0_1);
        f166149s = context.getResources().getColor(R.color.Brand_Alpha_0_3);
        this.f166160i = new e4("VoicePrintVolumeMeter", (d4) new t0(this), true);
    }

    public final void b() {
        View view = this.f166157f;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        int[] iArr = new int[2];
        this.f166157f.getLocationOnScreen(iArr);
        if (iArr[0] == 0 || iArr[1] == 0) {
            return;
        }
        int width = this.f166157f.getWidth();
        int height = this.f166157f.getHeight();
        if (height == 0 || width == 0) {
            return;
        }
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        this.f166158g = iArr[0] + (width / 2);
        this.f166159h = (iArr[1] + (height / 2)) - iArr2[1];
        float f16 = width / 2.0f;
        this.f166161m = f16;
        this.f166162n = f166152v * f16;
        this.f166163o = f16;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f166166r) {
            if (this.f166158g == -1 || this.f166159h == -1) {
                b();
            }
            this.f166155d.setAlpha(f166150t);
            float f16 = this.f166163o;
            float f17 = this.f166162n;
            if (f16 > f17) {
                this.f166163o = f17;
            }
            float f18 = this.f166163o;
            float f19 = this.f166161m;
            if (f18 < f19) {
                this.f166163o = f19;
            }
            this.f166155d.setColor(f166149s);
            canvas.drawCircle(this.f166158g, this.f166159h, this.f166163o, this.f166155d);
        }
    }

    public void setArchView(View view) {
        this.f166157f = view;
    }

    public void setVolume(float f16) {
        if (f16 > this.f166164p) {
            this.f166165q = true;
        } else {
            this.f166165q = false;
        }
        this.f166164p = f16;
    }

    public VoicePrintVolumeMeter(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f166158g = -1;
        this.f166159h = -1;
        this.f166160i = null;
        this.f166161m = 0.0f;
        this.f166162n = 0.0f;
        this.f166163o = 0.0f;
        this.f166164p = -1.0f;
        this.f166165q = true;
        this.f166166r = false;
        a(context);
    }
}
