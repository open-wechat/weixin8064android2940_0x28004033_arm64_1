package com.tencent.mm.plugin.vlog.ui.thumb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import cc4.a;
import cc4.b;
import cc4.m;
import cc4.s0;
import cc4.v;
import com.tencent.mm.plugin.vlog.model.q0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import l65.k;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0012\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/thumb/FrameListView;", "Landroid/view/View;", "Lcc4/s0;", "thumbFetcherFactory", "Loh5/f0;", "setThumbFetcherFactory", "", "data", "setThumbFetcherExtraData", "Lcc4/a;", "info", "setTrackInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FrameListView extends View {

    /* renamed from: d */
    public final String f165945d;

    /* renamed from: e */
    public final Paint f165946e;

    /* renamed from: f */
    public a f165947f;

    /* renamed from: g */
    public final LinkedList f165948g;

    /* renamed from: h */
    public Bitmap f165949h;

    /* renamed from: i */
    public float f165950i;

    /* renamed from: m */
    public final Rect f165951m;

    /* renamed from: n */
    public final RectF f165952n;

    /* renamed from: o */
    public final Matrix f165953o;

    /* renamed from: p */
    public boolean f165954p;

    /* renamed from: q */
    public boolean f165955q;

    /* renamed from: r */
    public boolean f165956r;

    /* renamed from: s */
    public boolean f165957s;

    /* renamed from: t */
    public final Path f165958t;

    /* renamed from: u */
    public final RectF f165959u;

    /* renamed from: v */
    public final float f165960v;

    /* renamed from: w */
    public final float f165961w;

    /* renamed from: x */
    public k f165962x;

    /* renamed from: y */
    public s0 f165963y;

    /* renamed from: z */
    public Object f165964z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f165945d = "MicroMsg.FrameListView";
        Paint paint = new Paint();
        this.f165946e = paint;
        this.f165948g = new LinkedList();
        this.f165950i = 1.0f;
        this.f165951m = new Rect();
        this.f165952n = new RectF();
        this.f165953o = new Matrix();
        this.f165958t = new Path();
        this.f165959u = new RectF();
        this.f165960v = is4.a.b(context, 4);
        this.f165961w = is4.a.b(context, 4);
        this.f165963y = new b();
        paint.setColor(-65536);
        paint.setAntiAlias(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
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
            cc4.a r1 = r6.f165947f
            r0.append(r1)
            java.lang.String r1 = ", thumbList.size:"
            r0.append(r1)
            java.util.LinkedList r1 = r6.f165948g
            int r2 = r1.size()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = r6.f165945d
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            r7.save()
            android.graphics.Path r0 = r6.f165958t
            r7.clipPath(r0)
            cc4.a r0 = r6.f165947f
            r2 = 0
            if (r0 == 0) goto L3f
            boolean r0 = r0.f22834h
            r3 = 1
            if (r0 != r3) goto L3f
            goto L40
        L3f:
            r3 = r2
        L40:
            android.graphics.Paint r0 = r6.f165946e
            r4 = 0
            if (r3 == 0) goto L56
            java.lang.Object r1 = ph5.n0.Y(r1, r2)
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 == 0) goto L7d
            android.graphics.Matrix r2 = r6.f165953o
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
            android.graphics.Rect r3 = r6.f165951m
            android.graphics.RectF r5 = r6.f165952n
            if (r2 == 0) goto L70
            r7.drawBitmap(r2, r3, r5, r0)
            goto L77
        L70:
            android.graphics.Bitmap r2 = r6.f165949h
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
            android.graphics.RectF r1 = r6.f165959u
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.thumb.FrameListView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), i17);
        RectF rectF = this.f165952n;
        float f16 = defaultSize;
        rectF.bottom = f16;
        int defaultSize2 = View.getDefaultSize(getSuggestedMinimumWidth(), i16);
        a aVar = this.f165947f;
        Rect rect = this.f165951m;
        if (aVar != null) {
            int i18 = aVar.f22827a;
            rect.right = i18;
            int i19 = aVar.f22828b;
            rect.bottom = i19;
            float f17 = (1.0f * f16) / i19;
            this.f165950i = f17;
            float f18 = f17 * i18;
            rectF.right = f18;
            defaultSize2 = (int) (f18 * aVar.f22832f);
        }
        if (aVar != null && aVar.f22834h) {
            Matrix matrix = this.f165953o;
            float f19 = rect.right;
            float f26 = rect.bottom;
            o.g(matrix, "<this>");
            q0.b(matrix, new RectF(0.0f, 0.0f, f19, f26), new RectF(0.0f, 0.0f, f16, f16));
            defaultSize2 = defaultSize;
        }
        boolean z16 = this.f165954p;
        float f27 = this.f165961w;
        RectF rectF2 = this.f165959u;
        if (z16) {
            rectF2.left = 0.0f;
        } else {
            rectF2.left = f27;
        }
        if (this.f165955q) {
            rectF2.right = defaultSize2;
        } else {
            rectF2.right = defaultSize2 - f27;
        }
        StringBuilder sb6 = new StringBuilder("onMeasure: ");
        sb6.append(this.f165954p);
        sb6.append(' ');
        sb6.append(this.f165955q);
        sb6.append(", ");
        sb6.append(defaultSize2);
        sb6.append(' ');
        sb6.append(defaultSize);
        sb6.append(", thumbScale:");
        sb6.append(this.f165950i);
        sb6.append(", trackInfo.width:");
        a aVar2 = this.f165947f;
        sb6.append(aVar2 != null ? Integer.valueOf(aVar2.f22827a) : null);
        sb6.append(", thumbDrawRect.right:");
        sb6.append(rectF.right);
        m2.j(this.f165945d, sb6.toString(), null);
        rectF2.bottom = f16;
        Path path = this.f165958t;
        path.reset();
        boolean z17 = this.f165956r;
        float f28 = this.f165960v;
        float f29 = z17 ? 0.0f : f28;
        float f36 = this.f165957s ? 0.0f : f28;
        path.addRoundRect(rectF2, new float[]{f29, f29, f36, f36, f36, f36, f29, f29}, Path.Direction.CW);
        setMeasuredDimension(defaultSize2, defaultSize);
    }

    public final void setThumbFetcherExtraData(Object obj) {
        this.f165964z = obj;
    }

    public final void setThumbFetcherFactory(s0 thumbFetcherFactory) {
        o.g(thumbFetcherFactory, "thumbFetcherFactory");
        this.f165963y = thumbFetcherFactory;
        m2.j(this.f165945d, "clearThumb", null);
        this.f165948g.clear();
        this.f165949h = null;
        postInvalidate();
    }

    public final void setTrackInfo(a info) {
        LinkedList<m> linkedList;
        o.g(info, "info");
        this.f165947f = info;
        LinkedList linkedList2 = this.f165948g;
        linkedList2.clear();
        a aVar = this.f165947f;
        if (aVar != null && (linkedList = aVar.f22833g) != null) {
            for (m mVar : linkedList) {
                linkedList2.add(null);
            }
        }
        l.d(h2.f293122d, p1.f293216c, null, new v(this, null), 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
