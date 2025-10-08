package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import com.tencent.mm.kiss.widget.textview.PLTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public class SnsPostDescPreloadTextView extends PLTextView {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f161046r = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f161047f;

    /* renamed from: g, reason: collision with root package name */
    public int f161048g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f161049h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f161050i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f161051m;

    /* renamed from: n, reason: collision with root package name */
    public b3 f161052n;

    /* renamed from: o, reason: collision with root package name */
    public final int f161053o;

    /* renamed from: p, reason: collision with root package name */
    public Map f161054p;

    /* renamed from: q, reason: collision with root package name */
    public final a3 f161055q;

    public SnsPostDescPreloadTextView(Context context) {
        super(context);
        this.f161047f = true;
        this.f161048g = 0;
        this.f161049h = false;
        this.f161050i = false;
        this.f161051m = false;
        this.f161052n = null;
        this.f161053o = ViewConfiguration.getLongPressTimeout();
        this.f161055q = new a3(this);
    }

    private int getPostDescWidth() {
        SnsMethodCalculate.markStartTimeMs("getPostDescWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        int i16 = this.f161048g;
        if (i16 > 0) {
            SnsMethodCalculate.markEndTimeMs("getPostDescWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
            return i16;
        }
        c3.a();
        int iE = c3.f161246e.e();
        SnsMethodCalculate.markEndTimeMs("getPostDescWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        return iE;
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView
    public yg0.a b() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("initConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        this.f161047f = true;
        c3.a();
        yg0.a aVarC = c3.f161246e.c();
        SnsMethodCalculate.markEndTimeMs("initConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        return aVarC;
    }

    @Override // com.tencent.mm.kiss.widget.textview.PLTextView
    public void g(CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("onHitLayoutCache", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        SnsMethodCalculate.markEndTimeMs("onHitLayoutCache", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    @Override // com.tencent.mm.kiss.widget.textview.PLTextView
    public void h(CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("onMissLayoutCache", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        if (charSequence != null) {
            f(charSequence, true);
        }
        SnsMethodCalculate.markEndTimeMs("onMissLayoutCache", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    @Override // com.tencent.mm.kiss.widget.textview.PLTextView, com.tencent.mm.kiss.widget.textview.StaticTextView, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        super.onMeasure(i16, i17);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            java.lang.String r0 = "onTouchEvent"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r12.getActionMasked()
            com.tencent.mm.plugin.sns.ui.widget.a3 r3 = r11.f161055q
            r4 = 1
            if (r2 == 0) goto Lcf
            r5 = 0
            if (r2 == r4) goto L22
            r4 = 3
            if (r2 == r4) goto L19
            goto Ld7
        L19:
            r11.f161049h = r5
            r11.f161050i = r5
            r11.removeCallbacks(r3)
            goto Ld7
        L22:
            boolean r2 = r11.f161049h
            if (r2 != 0) goto Lc7
            boolean r2 = r11.f161050i
            if (r2 == 0) goto Lc7
            boolean r2 = r11.f161051m
            if (r2 != 0) goto Lc7
            java.lang.String r2 = "shrinkOrSpreadContent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.Object r6 = r11.getTag()
            boolean r6 = r6 instanceof com.tencent.mm.plugin.sns.ui.fm
            r7 = 0
            java.lang.String r8 = "MicroMsg.SnsPostDescPreloadTextView"
            if (r6 != 0) goto L4a
            java.lang.String r4 = "shrinkOrSpreadContent: skip"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r4, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto Lc7
        L4a:
            java.lang.Object r6 = r11.getTag()
            com.tencent.mm.plugin.sns.ui.fm r6 = (com.tencent.mm.plugin.sns.ui.fm) r6
            if (r6 != 0) goto L5c
            java.lang.String r4 = "shrinkOrSpreadContent: SnsPostDescInfo null"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r4, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto Lc7
        L5c:
            java.util.Map r9 = r11.f161054p
            if (r9 == 0) goto Lbe
            java.lang.String r6 = r6.f158577b
            boolean r9 = r9.containsKey(r6)
            if (r9 == 0) goto L7b
            java.util.Map r9 = r11.f161054p
            java.lang.Object r9 = r9.get(r6)
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L7b
            goto Lbe
        L7b:
            java.util.Map r7 = r11.f161054p
            boolean r7 = r7.containsKey(r6)
            if (r7 == 0) goto Laa
            java.util.Map r7 = r11.f161054p
            java.lang.Object r7 = r7.get(r6)
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto Laa
            java.util.Map r4 = r11.f161054p
            r7 = 2
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r4.put(r6, r7)
            com.tencent.mm.plugin.sns.ui.widget.b3 r4 = r11.f161052n
            if (r4 == 0) goto La6
            r4.a()
        La6:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto Lc7
        Laa:
            java.util.Map r7 = r11.f161054p
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7.put(r6, r4)
            com.tencent.mm.plugin.sns.ui.widget.b3 r4 = r11.f161052n
            if (r4 == 0) goto Lba
            r4.b()
        Lba:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto Lc7
        Lbe:
            java.lang.String r4 = "shrinkOrSpreadContent: collapseibleMap error"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r4, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        Lc7:
            r11.f161049h = r5
            r11.f161050i = r5
            r11.removeCallbacks(r3)
            goto Ld7
        Lcf:
            r11.f161050i = r4
            int r2 = r11.f161053o
            long r4 = (long) r2
            r11.postDelayed(r3, r4)
        Ld7:
            boolean r12 = super.onTouchEvent(r12)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCollapseibleMap(Map<String, Integer> map) {
        SnsMethodCalculate.markStartTimeMs("setCollapseibleMap", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        this.f161054p = map;
        SnsMethodCalculate.markEndTimeMs("setCollapseibleMap", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    public void setIsAd(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        this.f161051m = z16;
        SnsMethodCalculate.markEndTimeMs("setIsAd", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView
    public void setMaxLines(int i16) {
        int postDescWidth;
        SnsMethodCalculate.markStartTimeMs("setMaxLines", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        if (getText() == null) {
            super.setMaxLines(i16);
        }
        boolean z16 = false;
        if (i16 < 7) {
            if (this.f161047f) {
                c3.a();
                setConfig(c3.f161246e.d());
                this.f161047f = false;
                z16 = true;
            }
        } else if (!this.f161047f) {
            c3.a();
            setConfig(c3.f161246e.c());
            this.f161047f = true;
            z16 = true;
        }
        if (z16) {
            xg0.g gVarB = xg0.c.f423322b.b(getConfig(), getText());
            if (gVarB == null && (postDescWidth = getPostDescWidth()) > 0) {
                gVarB = xg0.e.d(getText(), postDescWidth, getConfig()).a();
            }
            if (gVarB != null) {
                setTextLayout(gVarB);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setMaxLines", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    public void setShrinkOrSpreadListener(b3 b3Var) {
        SnsMethodCalculate.markStartTimeMs("setShrinkOrSpreadListener", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        this.f161052n = b3Var;
        SnsMethodCalculate.markEndTimeMs("setShrinkOrSpreadListener", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    public void setSpecialWidth(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSpecialWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        this.f161048g = i16;
        SnsMethodCalculate.markEndTimeMs("setSpecialWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
    }

    public SnsPostDescPreloadTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161047f = true;
        this.f161048g = 0;
        this.f161049h = false;
        this.f161050i = false;
        this.f161051m = false;
        this.f161052n = null;
        this.f161053o = ViewConfiguration.getLongPressTimeout();
        this.f161055q = new a3(this);
    }

    public SnsPostDescPreloadTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f161047f = true;
        this.f161048g = 0;
        this.f161049h = false;
        this.f161050i = false;
        this.f161051m = false;
        this.f161052n = null;
        this.f161053o = ViewConfiguration.getLongPressTimeout();
        this.f161055q = new a3(this);
    }
}
