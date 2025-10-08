package qv3;

import android.content.Context;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c extends a {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public float f340519J;
    public float K;
    public float L;
    public final float[] M;

    /* renamed from: w, reason: collision with root package name */
    public float f340520w;

    /* renamed from: x, reason: collision with root package name */
    public float f340521x;

    /* renamed from: y, reason: collision with root package name */
    public float f340522y;

    /* renamed from: z, reason: collision with root package name */
    public float f340523z;

    public c(Context context) {
        super(context);
        this.f340520w = 0.0f;
        this.f340521x = 0.0f;
        this.f340522y = 0.0f;
        this.f340523z = 0.0f;
        this.A = 1.0f;
        this.B = 1.0f;
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = false;
        this.f340519J = 0.0f;
        this.K = 0.0f;
        this.L = 1.0f;
        this.M = new float[16];
    }

    public void g(Rect rect) {
        SnsMethodCalculate.markStartTimeMs("getGlobalVisibleRect", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        h hVar = this.f340516t;
        Rect globalVisibleRect = hVar != null ? hVar.getGlobalVisibleRect() : null;
        if (globalVisibleRect == null) {
            globalVisibleRect = new Rect();
        }
        SnsMethodCalculate.markStartTimeMs("getX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        float f16 = this.f340519J;
        SnsMethodCalculate.markStartTimeMs("getTranslationX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        float f17 = this.f340520w;
        SnsMethodCalculate.markEndTimeMs("getTranslationX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        SnsMethodCalculate.markEndTimeMs("getX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        rect.left = ((int) (f16 + f17)) + globalVisibleRect.left;
        SnsMethodCalculate.markStartTimeMs("getY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        float f18 = this.K;
        SnsMethodCalculate.markStartTimeMs("getTranslationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        float f19 = this.f340521x;
        SnsMethodCalculate.markEndTimeMs("getTranslationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        SnsMethodCalculate.markEndTimeMs("getY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        int i16 = ((int) (f18 + f19)) + globalVisibleRect.top;
        rect.top = i16;
        rect.right = (int) (rect.left + this.f340500d);
        rect.bottom = (int) (i16 + this.f340501e);
        SnsMethodCalculate.markEndTimeMs("getGlobalVisibleRect", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
    }

    public final float h(float f16) {
        SnsMethodCalculate.markStartTimeMs("getNormalizedDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        SnsMethodCalculate.markStartTimeMs("getBaseDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        float f17 = this.f340515s;
        SnsMethodCalculate.markEndTimeMs("getBaseDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        float f18 = f16 / (f17 * 0.5f);
        SnsMethodCalculate.markEndTimeMs("getNormalizedDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        return f18;
    }

    public void i(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("layout", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        this.f340519J = i16;
        this.K = i17;
        SnsMethodCalculate.markStartTimeMs("setSize", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        this.f340500d = i18 - i16;
        this.f340501e = i19 - i17;
        c();
        SnsMethodCalculate.markEndTimeMs("setSize", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        SnsMethodCalculate.markEndTimeMs("layout", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[PHI: r2
  0x000d: PHI (r2v2 float) = (r2v0 float), (r2v1 float) binds: [B:3:0x000b, B:6:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(float r5) {
        /*
            r4 = this;
            java.lang.String r0 = "setAlpha"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 >= 0) goto Lf
        Ld:
            r5 = r2
            goto L16
        Lf:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 <= 0) goto L16
            goto Ld
        L16:
            r4.L = r5
            r4.c()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qv3.c.j(float):void");
    }

    public void k(b bVar) {
        SnsMethodCalculate.markStartTimeMs("setLayoutParams", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        this.f340519J = ((FrameLayout.LayoutParams) bVar).leftMargin;
        this.K = ((FrameLayout.LayoutParams) bVar).topMargin;
        int i16 = ((FrameLayout.LayoutParams) bVar).width;
        int i17 = ((FrameLayout.LayoutParams) bVar).height;
        SnsMethodCalculate.markStartTimeMs("setSize", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        this.f340500d = i16;
        this.f340501e = i17;
        c();
        SnsMethodCalculate.markEndTimeMs("setSize", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        SnsMethodCalculate.markEndTimeMs("setLayoutParams", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
    }

    public void l(float f16) {
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("setStaticRotation", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
        this.f340518v = f16;
        SnsMethodCalculate.markStartTimeMs("requestLayout", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        SnsMethodCalculate.markStartTimeMs("isAttached", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        boolean z16 = this.f340514r;
        SnsMethodCalculate.markEndTimeMs("isAttached", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        if (z16 && (i16 = this.f340498b) != 0 && (i17 = this.f340499c) != 0) {
            e(i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("requestLayout", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        c();
        SnsMethodCalculate.markEndTimeMs("setStaticRotation", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
    }
}
