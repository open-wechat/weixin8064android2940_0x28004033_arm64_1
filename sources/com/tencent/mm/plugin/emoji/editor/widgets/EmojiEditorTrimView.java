package com.tencent.mm.plugin.emoji.editor.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Range;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc4.a;
import cc4.c1;
import cc4.m;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import f12.o2;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import jb0.v;
import je0.c;
import ji5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import l65.h;
import l65.k;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import ut1.e0;
import ut1.f0;
import ut1.g0;
import ut1.i0;
import ut1.j0;
import vt1.q;
import vt1.r;
import vt1.s;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0002!\"#$B'\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0014\u00a2\u0006\u0004\b\u001f\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u00148\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTrimView;", "Landroid/widget/FrameLayout;", "Lut1/e0;", "d", "Lut1/e0;", "getCallback", "()Lut1/e0;", "setCallback", "(Lut1/e0;)V", "callback", "", "value", "e", "F", "setTrimStart", "(F)V", "trimStart", "f", "setTrimEnd", "trimEnd", "", "x", "I", "getThumbSize", "()I", "thumbSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ut1/f0", "ut1/g0", "ut1/h0", "ut1/i0", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiEditorTrimView extends FrameLayout {
    public final Paint A;
    public final Paint B;
    public Range C;
    public float D;
    public x0 E;
    public List F;
    public final HashSet G;
    public final RecyclerView H;
    public final i0 I;

    /* renamed from: J */
    public int f92124J;
    public Range K;
    public boolean L;

    /* renamed from: d, reason: from kotlin metadata */
    public e0 callback;

    /* renamed from: e, reason: from kotlin metadata */
    public float trimStart;

    /* renamed from: f, reason: from kotlin metadata */
    public float trimEnd;

    /* renamed from: g */
    public final Bitmap f92128g;

    /* renamed from: h */
    public final Bitmap f92129h;

    /* renamed from: i */
    public float f92130i;

    /* renamed from: m */
    public final RectF f92131m;

    /* renamed from: n */
    public final RectF f92132n;

    /* renamed from: o */
    public final Paint f92133o;

    /* renamed from: p */
    public final Paint f92134p;

    /* renamed from: q */
    public final int f92135q;

    /* renamed from: r */
    public float f92136r;

    /* renamed from: s */
    public float f92137s;

    /* renamed from: t */
    public float f92138t;

    /* renamed from: u */
    public float f92139u;

    /* renamed from: v */
    public f0 f92140v;

    /* renamed from: w */
    public Range f92141w;

    /* renamed from: x, reason: from kotlin metadata */
    public final int thumbSize;

    /* renamed from: y */
    public final int f92143y;

    /* renamed from: z */
    public final float f92144z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiEditorTrimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final void setTrimEnd(float f16) {
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        this.trimEnd = f16;
        requestLayout();
    }

    private final void setTrimStart(float f16) {
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        this.trimStart = f16;
        requestLayout();
    }

    public final boolean a(int i16) {
        f0 f0Var = this.f92140v;
        if (f0Var == f0.f375585e) {
            float f16 = this.f92138t + i16;
            float f17 = this.trimEnd;
            Object upper = this.C.getUpper();
            o.f(upper, "getUpper(...)");
            float fMax = Math.max(0.0f, f17 - d(((Number) upper).floatValue()));
            float f18 = this.trimEnd;
            Object lower = this.C.getLower();
            o.f(lower, "getLower(...)");
            float fE = p.e(f16, fMax, f18 - d(((Number) lower).floatValue()));
            if (!(fE == this.trimStart)) {
                setTrimStart(fE);
                invalidate();
                return true;
            }
        } else if (f0Var == f0.f375586f) {
            float f19 = this.trimStart;
            Object upper2 = this.C.getUpper();
            o.f(upper2, "getUpper(...)");
            float fMin = Math.min(f19 + d(((Number) upper2).floatValue()), (getWidth() - (this.f92143y * 2)) - (this.f92130i * 2));
            float f26 = this.f92139u + i16;
            float f27 = this.trimStart;
            Object lower2 = this.C.getLower();
            o.f(lower2, "getLower(...)");
            float fE2 = p.e(f26, f27 + d(((Number) lower2).floatValue()), fMin);
            if (!(fE2 == this.trimEnd)) {
                setTrimEnd(fE2);
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final int b(float f16) {
        return (int) ((f16 / this.thumbSize) * this.D);
    }

    public final void c(float f16, List times) {
        s sVar;
        k kVar;
        o.g(times, "times");
        this.D = f16;
        ArrayList arrayList = new ArrayList(d0.q(times, 10));
        Iterator it = times.iterator();
        while (it.hasNext()) {
            arrayList.add(new g0(((Number) it.next()).longValue(), null, 2, null));
        }
        this.F = arrayList;
        List listI0 = n0.I0(times, 10);
        this.G.addAll(listI0);
        e0 e0Var = this.callback;
        if (e0Var != null && (kVar = (sVar = ((r) e0Var).f386048a).f386049g) != null) {
            ((h) kVar).a(listI0, new q(sVar));
        }
        this.I.notifyDataSetChanged();
        int size = times.size();
        int i16 = this.thumbSize;
        Object upper = this.C.getUpper();
        o.f(upper, "getUpper(...)");
        setTrimEnd(Math.min(size * i16, d(((Number) upper).floatValue())));
        m2.j("MicroMsg.EmojiEditorTrimView", "max duration: " + b(times.size() * i16) + ", trimEnd: " + this.trimEnd, null);
    }

    public final float d(float f16) {
        return (f16 / this.D) * this.thumbSize;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        f0 f0Var = this.f92140v;
        f0 f0Var2 = f0.f375584d;
        int i16 = this.f92143y;
        if (f0Var == f0Var2) {
            float f16 = this.f92136r + i16 + this.f92130i;
            canvas.drawRect(f16, 0.0f, f16 + this.f92135q, getHeight(), this.f92133o);
        }
        RectF rectF = this.f92131m;
        rectF.offsetTo(i16 + this.trimStart, 0.0f);
        RectF rectF2 = this.f92132n;
        float f17 = this.trimStart;
        rectF2.offsetTo(i16 + f17 + this.f92130i + (this.trimEnd - f17), 0.0f);
        float f18 = this.f92144z;
        float f19 = rectF.left;
        float height = getHeight();
        float f26 = this.f92144z;
        Paint paint = this.f92134p;
        canvas.drawRect(0.0f, f18, f19, height - f26, paint);
        canvas.drawRect(rectF2.right, this.f92144z, getWidth(), getHeight() - f26, paint);
        float f27 = 1;
        float f28 = 2;
        Paint paint2 = this.A;
        canvas.drawLine(rectF.right - f27, f26 / f28, rectF2.left + f27, f26 / f28, paint2);
        canvas.drawLine(rectF.right - f27, (f26 / f28) + (getHeight() - f26), rectF2.left + f27, (getHeight() - f26) + (f26 / f28), paint2);
        Paint paint3 = this.B;
        canvas.drawBitmap(this.f92129h, (Rect) null, rectF, paint3);
        canvas.drawBitmap(this.f92128g, (Rect) null, rectF2, paint3);
    }

    public final e0 getCallback() {
        return this.callback;
    }

    public final int getThumbSize() {
        return this.thumbSize;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E = y0.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y0.e(this.E, null, 1, null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (event.getActionMasked() == 0 && (this.f92131m.contains(event.getX(), event.getY()) || this.f92132n.contains(event.getX(), event.getY()))) {
            return true;
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        float height = getHeight();
        Bitmap bitmap = this.f92128g;
        float height2 = (height / bitmap.getHeight()) * bitmap.getWidth();
        this.f92130i = height2;
        this.f92131m.set(0.0f, 0.0f, height2, getHeight());
        this.f92132n.set(0.0f, 0.0f, this.f92130i, getHeight());
        float f16 = i16;
        float f17 = this.f92130i * 2;
        int i26 = this.f92143y;
        int i27 = this.thumbSize;
        float f18 = (((int) (f16 - (f17 + (i26 * 2)))) / i27) * i27;
        e0 e0Var = this.callback;
        if (e0Var != null) {
            float f19 = i27 / f18;
            Object upper = this.C.getUpper();
            o.f(upper, "getUpper(...)");
            m2.j("MicroMsg.VideoRenderViewController", "onThumbDurationPredicted, duration: " + (f19 * ((Number) upper).floatValue()), null);
            StringBuilder sb6 = new StringBuilder("loading video thumb info, path: ");
            s sVar = ((r) e0Var).f386048a;
            File file = sVar.f386022f;
            sb6.append(file != null ? file.getAbsolutePath() : null);
            m2.j("MicroMsg.VideoRenderViewController", sb6.toString(), null);
            v vVar = (v) bv4.n0.c(v.class);
            File file2 = sVar.f386022f;
            String absolutePath = file2 != null ? file2.getAbsolutePath() : null;
            o.d(absolutePath);
            o2 o2Var = (o2) vVar;
            a aVarDa = o2Var.da(o2Var.ga(absolutePath, false));
            aVarDa.f22832f = (float) Math.ceil(sVar.f386019c / r12);
            aVarDa.g();
            StringBuilder sb7 = new StringBuilder("thumb info generated, frames count: ");
            LinkedList linkedList = aVarDa.f22833g;
            sb7.append(linkedList.size());
            m2.j("MicroMsg.VideoRenderViewController", sb7.toString(), null);
            h hVarA = h.f296176h.a(((c1) aVarDa).f22853n.f165556l);
            EmojiEditorTrimView emojiEditorTrimView = sVar.f386050h;
            if (emojiEditorTrimView == null) {
                o.o("trimView");
                throw null;
            }
            int thumbSize = emojiEditorTrimView.getThumbSize();
            EmojiEditorTrimView emojiEditorTrimView2 = sVar.f386050h;
            if (emojiEditorTrimView2 == null) {
                o.o("trimView");
                throw null;
            }
            hVarA.setSize(thumbSize, emojiEditorTrimView2.getThumbSize());
            sVar.f386049g = hVarA;
            EmojiEditorTrimView emojiEditorTrimView3 = sVar.f386050h;
            if (emojiEditorTrimView3 == null) {
                o.o("trimView");
                throw null;
            }
            float f26 = sVar.f386019c / aVarDa.f22832f;
            ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((m) it.next()).f22880a));
            }
            emojiEditorTrimView3.c(f26, arrayList);
        }
        RecyclerView recyclerView = this.H;
        float f27 = this.f92130i;
        recyclerView.setPadding((int) (i26 + f27), 0, (int) (f27 + i26), 0);
        float paddingLeft = (f16 - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
        if (this.L) {
            Object lower = this.K.getLower();
            o.f(lower, "getLower(...)");
            int iD = (int) d(((Number) lower).floatValue());
            Object lower2 = this.K.getLower();
            o.f(lower2, "getLower(...)");
            float fD = d(((Number) lower2).floatValue());
            float fMax = Math.max(d(this.F.size() * this.D) - paddingLeft, 0.0f);
            if (fD > fMax) {
                float f28 = fD - fMax;
                this.f92138t = f28;
                float fFloatValue = ((Number) this.K.getUpper()).floatValue();
                Object lower3 = this.K.getLower();
                o.f(lower3, "getLower(...)");
                this.f92139u = f28 + d(fFloatValue - ((Number) lower3).floatValue());
            } else {
                this.f92138t = d(0.0f);
                float fFloatValue2 = ((Number) this.K.getUpper()).floatValue();
                Object lower4 = this.K.getLower();
                o.f(lower4, "getLower(...)");
                this.f92139u = d(fFloatValue2 - ((Number) lower4).floatValue());
            }
            setTrimStart(this.f92138t);
            setTrimEnd(this.f92139u);
            recyclerView.post(new j0(this, iD));
            this.L = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0064  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setCallback(e0 e0Var) {
        this.callback = e0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiEditorTrimView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Bitmap bitmapY = x.Y(R.raw.video_emoji_trim_thumb, getResources().getDisplayMetrics().density);
        this.f92128g = bitmapY;
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, 1.0f, bitmapY.getWidth() / 2.0f, bitmapY.getHeight() / 2.0f);
        int width = bitmapY.getWidth();
        int height = bitmapY.getHeight();
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmapY);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTrimView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTrimView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "run(...)");
        this.f92129h = bitmapCreateBitmap;
        this.f92131m = new RectF();
        this.f92132n = new RectF();
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.f92133o = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Integer.MIN_VALUE);
        paint2.setStyle(Paint.Style.FILL);
        this.f92134p = paint2;
        this.f92135q = (int) (getResources().getDisplayMetrics().density * 2);
        this.f92137s = -1.0f;
        this.f92140v = f0.f375584d;
        this.f92141w = new Range(Float.valueOf(0.0f), Float.valueOf(0.0f));
        int i17 = (int) (getResources().getDisplayMetrics().density * 48);
        this.thumbSize = i17;
        this.f92143y = (int) (getResources().getDisplayMetrics().density * 24);
        float f16 = getResources().getDisplayMetrics().density * 2.0f;
        this.f92144z = f16;
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setStrokeWidth(f16);
        this.A = paint3;
        this.B = new Paint(1);
        this.C = new Range(Float.valueOf(500.0f), Float.valueOf(5000.0f));
        this.E = y0.b();
        this.F = p0.f327427d;
        this.G = new HashSet();
        RecyclerView recyclerView = new RecyclerView(context, null);
        this.H = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        i0 i0Var = new i0(this);
        this.I = i0Var;
        this.K = new Range(Float.valueOf(500.0f), Float.valueOf(5000.0f));
        setClipToPadding(false);
        setClipChildren(false);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        recyclerView.setAdapter(i0Var);
        addView(recyclerView, new FrameLayout.LayoutParams(-1, i17, 16));
        recyclerView.f(new ut1.d0(this));
    }
}
