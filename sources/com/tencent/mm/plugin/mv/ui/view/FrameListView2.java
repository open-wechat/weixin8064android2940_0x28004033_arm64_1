package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0012\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/FrameListView2;", "Landroid/view/View;", "Lcc4/s0;", "thumbFetcherFactory", "Loh5/f0;", "setThumbFetcherFactory", "", "data", "setThumbFetcherExtraData", "Lcc4/a;", "info", "setTrackInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FrameListView2 extends View {

    /* renamed from: d, reason: collision with root package name */
    public final String f142782d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f142783e;

    /* renamed from: f, reason: collision with root package name */
    public cc4.a f142784f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f142785g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f142786h;

    /* renamed from: i, reason: collision with root package name */
    public float f142787i;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f142788m;

    /* renamed from: n, reason: collision with root package name */
    public final RectF f142789n;

    /* renamed from: o, reason: collision with root package name */
    public final Matrix f142790o;

    /* renamed from: p, reason: collision with root package name */
    public final Path f142791p;

    /* renamed from: q, reason: collision with root package name */
    public final RectF f142792q;

    /* renamed from: r, reason: collision with root package name */
    public final float f142793r;

    /* renamed from: s, reason: collision with root package name */
    public final float f142794s;

    /* renamed from: t, reason: collision with root package name */
    public l65.k f142795t;

    /* renamed from: u, reason: collision with root package name */
    public cc4.s0 f142796u;

    /* renamed from: v, reason: collision with root package name */
    public Object f142797v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameListView2(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f142782d = "MicroMsg.FrameListView";
        Paint paint = new Paint();
        this.f142783e = paint;
        this.f142785g = new LinkedList();
        this.f142787i = 1.0f;
        this.f142788m = new Rect();
        this.f142789n = new RectF();
        this.f142790o = new Matrix();
        this.f142791p = new Path();
        this.f142792q = new RectF();
        this.f142793r = is4.a.b(context, 4);
        this.f142794s = is4.a.b(context, 4);
        ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
        this.f142796u = new cc4.b();
        paint.setColor(-65536);
        paint.setAntiAlias(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r7) {
        /*
            r6 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.o.g(r7, r0)
            super.onDraw(r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onDraw, trackInfo:"
            r0.<init>(r1)
            cc4.a r1 = r6.f142784f
            r0.append(r1)
            java.lang.String r1 = ", thumbList.size:"
            r0.append(r1)
            java.util.LinkedList r1 = r6.f142785g
            int r2 = r1.size()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = r6.f142782d
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            r7.save()
            android.graphics.Path r0 = r6.f142791p
            r7.clipPath(r0)
            cc4.a r0 = r6.f142784f
            r2 = 0
            if (r0 == 0) goto L3f
            boolean r0 = r0.f22834h
            r3 = 1
            if (r0 != r3) goto L3f
            goto L40
        L3f:
            r3 = r2
        L40:
            android.graphics.Paint r0 = r6.f142783e
            r4 = 0
            if (r3 == 0) goto L56
            java.lang.Object r1 = ph5.n0.Y(r1, r2)
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 == 0) goto L7d
            android.graphics.Matrix r2 = r6.f142790o
            r7.concat(r2)
            r7.drawBitmap(r1, r4, r4, r0)
            goto L7d
        L56:
            java.util.Iterator r1 = r1.iterator()
        L5a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r1.next()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            android.graphics.Rect r3 = r6.f142788m
            android.graphics.RectF r5 = r6.f142789n
            if (r2 == 0) goto L70
            r7.drawBitmap(r2, r3, r5, r0)
            goto L77
        L70:
            android.graphics.Bitmap r2 = r6.f142786h
            if (r2 == 0) goto L77
            r7.drawBitmap(r2, r3, r5, r0)
        L77:
            float r2 = r5.right
            r7.translate(r2, r4)
            goto L5a
        L7d:
            r7.restore()
            android.graphics.drawable.Drawable r0 = r6.getBackground()
            if (r0 == 0) goto L9a
            android.graphics.RectF r1 = r6.f142792q
            float r2 = r1.left
            int r2 = (int) r2
            float r3 = r1.top
            int r3 = (int) r3
            float r4 = r1.right
            int r4 = (int) r4
            float r1 = r1.bottom
            int r1 = (int) r1
            r0.setBounds(r2, r3, r4, r1)
            r0.draw(r7)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.view.FrameListView2.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), i17);
        RectF rectF = this.f142789n;
        float f16 = defaultSize;
        rectF.bottom = f16;
        int defaultSize2 = View.getDefaultSize(getSuggestedMinimumWidth(), i16);
        cc4.a aVar = this.f142784f;
        Rect rect = this.f142788m;
        if (aVar != null) {
            int i18 = aVar.f22827a;
            rect.right = i18;
            int i19 = aVar.f22828b;
            rect.bottom = i19;
            float f17 = (1.0f * f16) / i19;
            this.f142787i = f17;
            float f18 = f17 * i18;
            rectF.right = f18;
            defaultSize2 = (int) (f18 * aVar.f22832f);
        }
        if (aVar != null && aVar.f22834h) {
            Matrix matrix = this.f142790o;
            float f19 = rect.right;
            float f26 = rect.bottom;
            kotlin.jvm.internal.o.g(matrix, "<this>");
            RectF rectF2 = new RectF(0.0f, 0.0f, f19, f26);
            RectF rectF3 = new RectF(0.0f, 0.0f, f16, f16);
            matrix.reset();
            float fMax = Math.max(rectF3.height() / rectF2.height(), rectF3.width() / rectF2.width());
            matrix.postTranslate(-rectF2.centerX(), -rectF2.centerY());
            matrix.postScale(fMax, fMax);
            matrix.postTranslate(rectF3.centerX(), rectF3.centerY());
            defaultSize2 = defaultSize;
        }
        RectF rectF4 = this.f142792q;
        float f27 = this.f142794s;
        rectF4.left = f27;
        rectF4.right = defaultSize2 - f27;
        StringBuilder sb6 = new StringBuilder("onMeasure: false false, ");
        sb6.append(defaultSize2);
        sb6.append(' ');
        sb6.append(defaultSize);
        sb6.append(", thumbScale:");
        sb6.append(this.f142787i);
        sb6.append(", trackInfo.width:");
        cc4.a aVar2 = this.f142784f;
        sb6.append(aVar2 != null ? Integer.valueOf(aVar2.f22827a) : null);
        sb6.append(", thumbDrawRect.right:");
        sb6.append(rectF.right);
        com.tencent.mm.sdk.platformtools.m2.j(this.f142782d, sb6.toString(), null);
        rectF4.bottom = f16;
        Path path = this.f142791p;
        path.reset();
        float f28 = this.f142793r;
        path.addRoundRect(rectF4, new float[]{f28, f28, f28, f28, f28, f28, f28, f28}, Path.Direction.CW);
        setMeasuredDimension(defaultSize2, defaultSize);
    }

    public final void setThumbFetcherExtraData(Object obj) {
        this.f142797v = obj;
    }

    public final void setThumbFetcherFactory(cc4.s0 thumbFetcherFactory) {
        kotlin.jvm.internal.o.g(thumbFetcherFactory, "thumbFetcherFactory");
        this.f142796u = thumbFetcherFactory;
        com.tencent.mm.sdk.platformtools.m2.j(this.f142782d, "clearThumb", null);
        this.f142785g.clear();
        this.f142786h = null;
        postInvalidate();
    }

    public final void setTrackInfo(cc4.a info) {
        LinkedList<cc4.m> linkedList;
        kotlin.jvm.internal.o.g(info, "info");
        this.f142784f = info;
        LinkedList linkedList2 = this.f142785g;
        linkedList2.clear();
        cc4.a aVar = this.f142784f;
        if (aVar != null && (linkedList = aVar.f22833g) != null) {
            for (cc4.m mVar : linkedList) {
                linkedList2.add(null);
            }
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new p(this, null), 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameListView2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
