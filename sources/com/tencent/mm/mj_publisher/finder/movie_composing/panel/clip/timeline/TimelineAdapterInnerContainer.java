package com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import com.tencent.maas.base.MJID;
import java.util.Objects;
import jp0.q;
import jp0.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mq0.h;
import oh5.g;
import oq0.n;
import pq0.a0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0012\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/timeline/TimelineAdapterInnerContainer;", "Landroid/view/View;", "Landroid/graphics/Path;", "cropPath", "Loh5/f0;", "setCropRect", "", "gapWidth", "setGapWidth", "", "d", "Loh5/g;", "getCornerRadius", "()F", "cornerRadius", "s", "getScreenWidth", "()I", "screenWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TimelineAdapterInnerContainer extends View {

    /* renamed from: d, reason: from kotlin metadata */
    public final g cornerRadius;

    /* renamed from: e */
    public boolean f65207e;

    /* renamed from: f */
    public boolean f65208f;

    /* renamed from: g */
    public final Path f65209g;

    /* renamed from: h */
    public boolean f65210h;

    /* renamed from: i */
    public n f65211i;

    /* renamed from: m */
    public a0 f65212m;

    /* renamed from: n */
    public h f65213n;

    /* renamed from: o */
    public Size f65214o;

    /* renamed from: p */
    public MJID f65215p;

    /* renamed from: q */
    public final Rect f65216q;

    /* renamed from: r */
    public final Rect f65217r;

    /* renamed from: s, reason: from kotlin metadata */
    public final g screenWidth;

    /* renamed from: t */
    public final Paint f65219t;

    /* renamed from: u */
    public final Rect f65220u;

    /* renamed from: v */
    public final Rect f65221v;

    /* renamed from: w */
    public int f65222w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimelineAdapterInnerContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final float getCornerRadius() {
        return ((Number) ((oh5.n) this.cornerRadius).getValue()).floatValue();
    }

    private final int getScreenWidth() {
        return ((Number) ((oh5.n) this.screenWidth).getValue()).intValue();
    }

    private final void setCropRect(Path path) {
        a0 a0Var = this.f65212m;
        if (a0Var == null) {
            o.o("timelineVM");
            throw null;
        }
        MJID mjid = this.f65215p;
        if (mjid == null) {
            o.o("currentSegmentID");
            throw null;
        }
        float left = !a0Var.D(mjid) ? getLeft() + (this.f65222w / 2) : getLeft();
        float top = getTop();
        a0 a0Var2 = this.f65212m;
        if (a0Var2 == null) {
            o.o("timelineVM");
            throw null;
        }
        MJID mjid2 = this.f65215p;
        if (mjid2 == null) {
            o.o("currentSegmentID");
            throw null;
        }
        float right = !a0Var2.E(mjid2) ? getRight() - (this.f65222w / 2) : getRight();
        float bottom = getBottom();
        if (this.f65207e) {
            path.moveTo(getCornerRadius() + left, top);
        } else {
            path.moveTo(left, top);
        }
        if (this.f65208f) {
            path.lineTo(right - getCornerRadius(), top);
            path.quadTo(right, top, right, getCornerRadius() + top);
            path.lineTo(right, bottom - getCornerRadius());
            path.quadTo(right, bottom, right - getCornerRadius(), bottom);
        } else {
            path.lineTo(right, top);
            path.lineTo(right, bottom);
        }
        if (this.f65207e) {
            path.lineTo(getCornerRadius() + left, bottom);
            path.quadTo(left, bottom, left, bottom - getCornerRadius());
            path.lineTo(left, getCornerRadius() + top);
            path.quadTo(left, top, getCornerRadius() + left, top);
        } else {
            path.lineTo(left, bottom);
            path.lineTo(left, top);
        }
        path.close();
    }

    public final void a(n thumbnailProvider, MJID segmentID, a0 timelineVM, h timelineLayoutCalculator, Size thumbnailSize, boolean z16) {
        o.g(thumbnailProvider, "thumbnailProvider");
        o.g(segmentID, "segmentID");
        o.g(timelineVM, "timelineVM");
        o.g(timelineLayoutCalculator, "timelineLayoutCalculator");
        o.g(thumbnailSize, "thumbnailSize");
        Objects.toString(this.f65216q);
        thumbnailSize.toString();
        this.f65211i = thumbnailProvider;
        this.f65212m = timelineVM;
        this.f65213n = timelineLayoutCalculator;
        this.f65214o = thumbnailSize;
        this.f65215p = segmentID;
        this.f65210h = true;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.TimelineAdapterInnerContainer.onDraw(android.graphics.Canvas):void");
    }

    public final void setGapWidth(int i16) {
        this.f65222w = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineAdapterInnerContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.cornerRadius = oh5.h.a(new q(context));
        this.f65207e = true;
        this.f65208f = true;
        this.f65209g = new Path();
        this.f65216q = new Rect();
        this.f65217r = new Rect();
        this.screenWidth = oh5.h.a(new r(context));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f65219t = paint;
        this.f65220u = new Rect();
        this.f65221v = new Rect();
    }
}
