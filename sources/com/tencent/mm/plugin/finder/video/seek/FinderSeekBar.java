package com.tencent.mm.plugin.finder.video.seek;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.tencent.mm.R;
import di5.l;
import hn2.a;
import hn2.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00021#B\u001b\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u00a2\u0006\u0004\b9\u0010:B#\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u0012\u0006\u0010;\u001a\u00020\u0007\u00a2\u0006\u0004\b9\u0010<J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016R0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R'\u0010)\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$8\u0006\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R'\u00104\u001a\u0012\u0012\u0004\u0012\u0002010\"j\b\u0012\u0004\u0012\u000201`$8\u0006\u00a2\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b3\u0010(\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/plugin/finder/video/seek/FinderSeekBar;", "Landroid/widget/SeekBar;", "", "progress", "Loh5/f0;", "setAnchorMark", "getAnchorMarkProgress", "", "visibility", "setVisibility", "Lkotlin/Function1;", "d", "Ldi5/l;", "getOnSeekBarVisibilityChange", "()Ldi5/l;", "setOnSeekBarVisibilityChange", "(Ldi5/l;)V", "onSeekBarVisibilityChange", "Landroid/graphics/drawable/Drawable;", "e", "Landroid/graphics/drawable/Drawable;", "getAnchorDrawable", "()Landroid/graphics/drawable/Drawable;", "setAnchorDrawable", "(Landroid/graphics/drawable/Drawable;)V", "anchorDrawable", "", "f", "Z", "getCheckAnchorIntersects", "()Z", "setCheckAnchorIntersects", "(Z)V", "checkAnchorIntersects", "Ljava/util/ArrayList;", "Lhn2/b;", "Lkotlin/collections/ArrayList;", "g", "Ljava/util/ArrayList;", "getTickMarkList", "()Ljava/util/ArrayList;", "tickMarkList", "h", "I", "getTickMarkVisibility", "()I", "setTickMarkVisibility", "(I)V", "tickMarkVisibility", "Lhn2/a;", "i", "getHighlightMarkList", "highlightMarkList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSeekBar extends SeekBar {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public l onSeekBarVisibilityChange;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Drawable anchorDrawable;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean checkAnchorIntersects;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final ArrayList tickMarkList;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int tickMarkVisibility;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final ArrayList highlightMarkList;

    /* renamed from: m, reason: collision with root package name */
    public float f123031m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int a(int i16, float f16, int i17) {
        return ((int) ((f16 * ((i16 - getPaddingLeft()) - getPaddingRight())) + 0.5f)) + (getPaddingLeft() - (i17 / 2));
    }

    public final void b(Drawable drawable, float f16, int i16, int i17) {
        o.g(drawable, "drawable");
        Rect rectCopyBounds = drawable.copyBounds();
        o.f(rectCopyBounds, "copyBounds(...)");
        rectCopyBounds.top = (getMeasuredHeight() - i17) / 2;
        rectCopyBounds.bottom = (getMeasuredHeight() + i17) / 2;
        int iA = a(getWidth(), f16, i16);
        rectCopyBounds.left = iA;
        rectCopyBounds.right = iA + i16;
        drawable.setBounds(rectCopyBounds);
    }

    public final Drawable getAnchorDrawable() {
        Drawable drawable = this.anchorDrawable;
        if (drawable != null) {
            return drawable;
        }
        o.o("anchorDrawable");
        throw null;
    }

    /* renamed from: getAnchorMarkProgress, reason: from getter */
    public final float getF123031m() {
        return this.f123031m;
    }

    public final boolean getCheckAnchorIntersects() {
        return this.checkAnchorIntersects;
    }

    public final ArrayList<a> getHighlightMarkList() {
        return this.highlightMarkList;
    }

    public final l getOnSeekBarVisibilityChange() {
        return this.onSeekBarVisibilityChange;
    }

    public final ArrayList<b> getTickMarkList() {
        return this.tickMarkList;
    }

    public final int getTickMarkVisibility() {
        return this.tickMarkVisibility;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Rect rect = null;
        if (this.f123031m > 0.0f) {
            int iSave = canvas.save();
            Drawable anchorDrawable = getAnchorDrawable();
            float f16 = this.f123031m;
            int width = getWidth();
            int intrinsicWidth = getAnchorDrawable().getIntrinsicWidth();
            int intrinsicHeight = getAnchorDrawable().getIntrinsicHeight();
            int iA = a(width, f16, intrinsicWidth);
            anchorDrawable.setBounds(new Rect(iA, (getMeasuredHeight() - intrinsicHeight) / 2, intrinsicWidth + iA, (getMeasuredHeight() + intrinsicHeight) / 2));
            Drawable thumb = getThumb();
            Rect bounds = thumb != null ? thumb.getBounds() : null;
            if (bounds == null || !this.checkAnchorIntersects || !Rect.intersects(bounds, getAnchorDrawable().getBounds())) {
                getAnchorDrawable().draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }
        ArrayList arrayList = this.tickMarkList;
        if (arrayList.size() > 0 && this.tickMarkVisibility == 0) {
            int iSave2 = canvas.save();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).f263427b.draw(canvas);
            }
            canvas.restoreToCount(iSave2);
        }
        ArrayList arrayList2 = this.highlightMarkList;
        if (arrayList2.size() > 0) {
            int iSave3 = canvas.save();
            Drawable thumb2 = getThumb();
            Rect bounds2 = thumb2 != null ? thumb2.getBounds() : null;
            if (bounds2 != null) {
                rect = new Rect(bounds2);
                rect.offset(getPaddingLeft() - getThumbOffset(), 0);
            }
            int iHeight = getProgressDrawable().getBounds().height();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                a aVar = (a) it5.next();
                int i16 = aVar.f263424f;
                if (iHeight > i16) {
                    i16 = aVar.f263425g;
                }
                int measuredHeight = getMeasuredHeight();
                Drawable drawable = aVar.f263427b;
                Rect rectCopyBounds = drawable.copyBounds();
                o.f(rectCopyBounds, "copyBounds(...)");
                rectCopyBounds.top = (measuredHeight - i16) / 2;
                rectCopyBounds.bottom = (measuredHeight + i16) / 2;
                int iA2 = a(getWidth(), aVar.f263426a, i16);
                rectCopyBounds.left = iA2;
                rectCopyBounds.right = iA2 + i16;
                drawable.setBounds(rectCopyBounds);
                if (rect == null || !Rect.intersects(rect, drawable.getBounds())) {
                    drawable.draw(canvas);
                }
            }
            canvas.restoreToCount(iSave3);
        }
    }

    public final void setAnchorDrawable(Drawable drawable) {
        o.g(drawable, "<set-?>");
        this.anchorDrawable = drawable;
    }

    public final void setAnchorMark(float f16) {
        this.f123031m = f16;
        invalidate();
    }

    public final void setCheckAnchorIntersects(boolean z16) {
        this.checkAnchorIntersects = z16;
    }

    public final void setOnSeekBarVisibilityChange(l lVar) {
        this.onSeekBarVisibilityChange = lVar;
    }

    public final void setTickMarkVisibility(int i16) {
        this.tickMarkVisibility = i16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        l lVar = this.onSeekBarVisibilityChange;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderSeekBar(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16, 0);
        o.g(context, "context");
        this.checkAnchorIntersects = true;
        this.tickMarkList = new ArrayList();
        this.tickMarkVisibility = 4;
        this.highlightMarkList = new ArrayList();
        Drawable drawable = getResources().getDrawable(R.drawable.d4i);
        o.f(drawable, "getDrawable(...)");
        setAnchorDrawable(drawable);
    }
}
