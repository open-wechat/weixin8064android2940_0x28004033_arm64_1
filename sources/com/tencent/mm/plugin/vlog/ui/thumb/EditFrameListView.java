package com.tencent.mm.plugin.vlog.ui.thumb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import cc4.c1;
import cc4.m;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import l65.k;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010 \u001a\u00020\u0002\u00a2\u0006\u0004\b!\u0010\"B\u001b\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\b!\u0010#R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u0011\u0010\u001b\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u0006\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/thumb/EditFrameListView;", "Landroid/view/View;", "", "z", "I", "getMinWidth", "()I", "setMinWidth", "(I)V", "minWidth", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getShowWidth", "setShowWidth", "showWidth", "B", "getTotalWidth", "setTotalWidth", "totalWidth", "C", "getFrameWidth", "setFrameWidth", "frameWidth", "D", "getTotalFrameWidth", "setTotalFrameWidth", "totalFrameWidth", "getValidWidth", "validWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditFrameListView extends View {

    /* renamed from: A, reason: from kotlin metadata */
    public int showWidth;

    /* renamed from: B, reason: from kotlin metadata */
    public int totalWidth;

    /* renamed from: C, reason: from kotlin metadata */
    public int frameWidth;

    /* renamed from: D, reason: from kotlin metadata */
    public int totalFrameWidth;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f165925d;

    /* renamed from: e, reason: collision with root package name */
    public c1 f165926e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f165927f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f165928g;

    /* renamed from: h, reason: collision with root package name */
    public float f165929h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f165930i;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f165931m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f165932n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f165933o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f165934p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f165935q;

    /* renamed from: r, reason: collision with root package name */
    public final Path f165936r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f165937s;

    /* renamed from: t, reason: collision with root package name */
    public final float f165938t;

    /* renamed from: u, reason: collision with root package name */
    public final float f165939u;

    /* renamed from: v, reason: collision with root package name */
    public k f165940v;

    /* renamed from: w, reason: collision with root package name */
    public final long f165941w;

    /* renamed from: x, reason: collision with root package name */
    public int f165942x;

    /* renamed from: y, reason: collision with root package name */
    public int f165943y;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public int minWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditFrameListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Paint paint = new Paint();
        this.f165925d = paint;
        this.f165927f = new LinkedList();
        this.f165929h = 1.0f;
        this.f165930i = new Rect();
        this.f165931m = new RectF();
        this.f165936r = new Path();
        this.f165937s = new RectF();
        this.f165938t = a.b(context, 4);
        this.f165939u = a.b(context, 4);
        this.f165941w = 3000L;
        paint.setColor(-65536);
        paint.setAntiAlias(true);
    }

    public final void a(c1 info, int i16, boolean z16, boolean z17) {
        float fD;
        long jD;
        LinkedList<m> linkedList;
        o.g(info, "info");
        this.f165926e = info;
        LinkedList linkedList2 = this.f165927f;
        linkedList2.clear();
        c1 c1Var = this.f165926e;
        if (c1Var != null && (linkedList = c1Var.f22833g) != null) {
            for (m mVar : linkedList) {
                linkedList2.add(null);
            }
        }
        int i17 = info.f22827a;
        Rect rect = this.f165930i;
        rect.right = i17;
        int i18 = info.f22828b;
        rect.bottom = i18;
        float f16 = i16;
        float f17 = (1.0f * f16) / i18;
        this.f165929h = f17;
        RectF rectF = this.f165931m;
        rectF.bottom = f16;
        float f18 = f17 * i17;
        rectF.right = f18;
        this.totalFrameWidth = (int) (f18 * info.f22832f);
        int i19 = this.totalFrameWidth;
        this.minWidth = (int) ((this.f165941w / info.d()) * i19);
        if (info.f22839m) {
            fD = i19 * info.f22831e;
            jD = info.d();
        } else if (info.f22838l) {
            fD = i19 * (info.d() - info.f22830d);
            jD = info.d();
        } else {
            fD = i19 * (info.f22831e - info.f22830d);
            jD = info.d();
        }
        this.frameWidth = (int) (fD / jD);
        this.f165942x = z16 ? a.b(getContext(), 8) : a.b(getContext(), 4);
        int iB = z17 ? a.b(getContext(), 8) : a.b(getContext(), 4);
        this.f165943y = iB;
        int i26 = this.frameWidth;
        int i27 = this.f165942x;
        this.showWidth = i26 + i27 + iB;
        this.totalWidth = this.totalFrameWidth + i27 + iB;
        l.d(h2.f293122d, p1.f293216c, null, new cc4.l(this, null), 2, null);
    }

    public final int getFrameWidth() {
        return this.frameWidth;
    }

    public final int getMinWidth() {
        return this.minWidth;
    }

    public final int getShowWidth() {
        return this.showWidth;
    }

    public final int getTotalFrameWidth() {
        return this.totalFrameWidth;
    }

    public final int getTotalWidth() {
        return this.totalWidth;
    }

    public final int getValidWidth() {
        float f16 = this.totalFrameWidth;
        o.d(this.f165926e);
        float f17 = f16 * (r1.f22831e - r1.f22830d);
        o.d(this.f165926e);
        return ((int) (f17 / r1.d())) + this.f165942x + this.f165943y;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        m2.j("MicroMsg.EditFrameListView", "onDraw: " + this + ", width:" + getWidth() + ", showWidth:" + this.showWidth + ", track:" + this.f165926e, null);
        canvas.translate((float) this.f165942x, 0.0f);
        canvas.save();
        canvas.clipPath(this.f165936r);
        c1 c1Var = this.f165926e;
        if (c1Var != null && !c1Var.f22839m) {
            canvas.translate(((-c1Var.f22830d) / c1Var.d()) * this.totalFrameWidth, 0.0f);
        }
        for (Bitmap bitmap : this.f165927f) {
            Paint paint = this.f165925d;
            Rect rect = this.f165930i;
            RectF rectF = this.f165931m;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, rect, rectF, paint);
            } else {
                Bitmap bitmap2 = this.f165928g;
                if (bitmap2 != null) {
                    canvas.drawBitmap(bitmap2, rect, rectF, paint);
                }
            }
            canvas.translate(rectF.right, 0.0f);
        }
        canvas.restore();
        Drawable background = getBackground();
        if (background != null) {
            RectF rectF2 = this.f165937s;
            background.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            background.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), i17);
        boolean z16 = this.f165932n;
        float f16 = this.f165939u;
        RectF rectF = this.f165937s;
        if (z16) {
            rectF.left = 0.0f;
        } else {
            rectF.left = f16;
        }
        if (this.f165933o) {
            rectF.right = this.frameWidth;
        } else {
            rectF.right = this.frameWidth - f16;
        }
        StringBuilder sb6 = new StringBuilder("onMeasure: ");
        sb6.append(this.f165932n);
        sb6.append(' ');
        sb6.append(this.f165933o);
        sb6.append(", ");
        sb6.append(getWidth());
        sb6.append(' ');
        sb6.append(defaultSize);
        sb6.append(", thumbScale:");
        sb6.append(this.f165929h);
        sb6.append(", trackInfo.width:");
        c1 c1Var = this.f165926e;
        sb6.append(c1Var != null ? Integer.valueOf(c1Var.f22827a) : null);
        sb6.append(", thumbDrawRect.right:");
        sb6.append(this.f165931m.right);
        m2.j("MicroMsg.EditFrameListView", sb6.toString(), null);
        rectF.bottom = defaultSize;
        Path path = this.f165936r;
        path.reset();
        boolean z17 = this.f165934p;
        float f17 = this.f165938t;
        float f18 = z17 ? 0.0f : f17;
        float f19 = this.f165935q ? 0.0f : f17;
        path.addRoundRect(rectF, new float[]{f18, f18, f19, f19, f19, f19, f18, f18}, Path.Direction.CW);
        super.onMeasure(i16, i17);
    }

    public final void setFrameWidth(int i16) {
        this.frameWidth = i16;
    }

    public final void setMinWidth(int i16) {
        this.minWidth = i16;
    }

    public final void setShowWidth(int i16) {
        this.showWidth = i16;
    }

    public final void setTotalFrameWidth(int i16) {
        this.totalFrameWidth = i16;
    }

    public final void setTotalWidth(int i16) {
        this.totalWidth = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditFrameListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
