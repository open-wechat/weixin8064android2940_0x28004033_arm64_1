package com.tencent.mm.plugin.vlog.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import ph5.d0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010 \u001a\u00020\u0002\u00a2\u0006\u0004\b!\u0010\"B\u001b\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\b!\u0010#J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/SliderTrackView;", "Landroid/view/View;", "", "pointCount", "Loh5/f0;", "setPointCount", b.INDEX, "setSelection", "color", "setTrackColor", "", "lineWidth", "setTrackLineWidth", "offset", "setStartOffset", "Landroid/graphics/drawable/Drawable;", "drawable", "setThumbDrawable", "", "getTrackPoint", "Lqb4/b;", "z", "Lqb4/b;", "getCallback", "()Lqb4/b;", "setCallback", "(Lqb4/b;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SliderTrackView extends View {

    /* renamed from: d */
    public final String f165831d;

    /* renamed from: e */
    public final int f165832e;

    /* renamed from: f */
    public float f165833f;

    /* renamed from: g */
    public float f165834g;

    /* renamed from: h */
    public float f165835h;

    /* renamed from: i */
    public float f165836i;

    /* renamed from: m */
    public boolean f165837m;

    /* renamed from: n */
    public boolean f165838n;

    /* renamed from: o */
    public final Paint f165839o;

    /* renamed from: p */
    public int f165840p;

    /* renamed from: q */
    public int f165841q;

    /* renamed from: r */
    public final int f165842r;

    /* renamed from: s */
    public final LinkedList f165843s;

    /* renamed from: t */
    public int f165844t;

    /* renamed from: u */
    public float f165845u;

    /* renamed from: v */
    public final Rect f165846v;

    /* renamed from: w */
    public int f165847w;

    /* renamed from: x */
    public int f165848x;

    /* renamed from: y */
    public Drawable f165849y;

    /* renamed from: z, reason: from kotlin metadata */
    public qb4.b callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderTrackView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f165831d = "MicroMsg.LabelSlider";
        Paint paint = new Paint();
        this.f165839o = paint;
        this.f165840p = 5;
        this.f165841q = a.h(context, R.dimen.db);
        this.f165842r = a.h(context, R.dimen.dv);
        this.f165843s = new LinkedList();
        this.f165846v = new Rect();
        this.f165847w = 48;
        this.f165848x = 48;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-855638017);
        paint.setStrokeWidth(a.g(context));
        this.f165832e = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final void a() {
        float f16 = this.f165845u;
        float f17 = this.f165848x / 2;
        Rect rect = this.f165846v;
        rect.top = (int) (f16 - f17);
        rect.bottom = (int) (f16 + f17);
        float f18 = ((PointF) this.f165843s.get(this.f165844t)).x;
        float f19 = this.f165847w / 2;
        rect.left = (int) (f18 - f19);
        rect.right = (int) (f18 + f19);
    }

    public final void b() {
        int width = getWidth();
        int i16 = this.f165841q;
        int i17 = (width - (i16 * 2)) / (this.f165840p - 1);
        float f16 = i16;
        float height = getHeight() / 2.0f;
        LinkedList linkedList = this.f165843s;
        linkedList.clear();
        linkedList.add(new PointF(f16, height));
        int i18 = this.f165840p - 1;
        for (int i19 = 0; i19 < i18; i19++) {
            linkedList.add(new PointF((i17 * i19) + f16 + i17, height));
        }
        this.f165845u = height;
        a();
        postInvalidate();
    }

    public final qb4.b getCallback() {
        return this.callback;
    }

    public final List<Float> getTrackPoint() {
        LinkedList linkedList = this.f165843s;
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((PointF) it.next()).x));
        }
        return arrayList;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        LinkedList linkedList = this.f165843s;
        if (linkedList.size() < 2) {
            return;
        }
        float height = getHeight() / 2.0f;
        int i16 = this.f165842r;
        float f16 = height - (i16 / 2);
        float f17 = (i16 / 2) + height;
        int i17 = 0;
        float f18 = ((PointF) linkedList.get(0)).x;
        float f19 = ((PointF) linkedList.get(0)).x;
        Paint paint = this.f165839o;
        canvas.drawLine(f18, f16, f19, f17, paint);
        int i18 = this.f165840p - 1;
        while (i17 < i18) {
            float f26 = ((PointF) linkedList.get(i17)).x;
            i17++;
            canvas.drawLine(f26, height, ((PointF) linkedList.get(i17)).x, height, paint);
            canvas.drawLine(((PointF) linkedList.get(i17)).x, f16, ((PointF) linkedList.get(i17)).x, f17, paint);
        }
        Drawable drawable = this.f165849y;
        if (drawable != null) {
            drawable.setBounds(this.f165846v);
        }
        Drawable drawable2 = this.f165849y;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00a3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.SliderTrackView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setCallback(qb4.b bVar) {
        this.callback = bVar;
    }

    public final void setPointCount(int i16) {
        if (i16 < 2) {
            m2.e(this.f165831d, "invalid pointCount " + i16, null);
            return;
        }
        this.f165840p = i16;
        b();
        if (this.f165844t >= i16) {
            int i17 = i16 - 1;
            this.f165844t = i17;
            qb4.b bVar = this.callback;
            if (bVar != null) {
                bVar.a(i17);
            }
        }
    }

    public final void setSelection(int i16) {
        this.f165844t = i16;
        a();
        invalidate();
    }

    public final void setStartOffset(int i16) {
        this.f165841q = i16;
        b();
    }

    public final void setThumbDrawable(Drawable drawable) {
        this.f165849y = drawable;
        this.f165847w = drawable != null ? drawable.getIntrinsicWidth() : 0;
        Drawable drawable2 = this.f165849y;
        this.f165848x = drawable2 != null ? drawable2.getIntrinsicHeight() : 0;
    }

    public final void setTrackColor(int i16) {
        this.f165839o.setColor(i16);
        postInvalidate();
    }

    public final void setTrackLineWidth(float f16) {
        this.f165839o.setStrokeWidth(f16);
        postInvalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SliderTrackView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
