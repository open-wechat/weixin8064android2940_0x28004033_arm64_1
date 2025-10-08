package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0003B'\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveAvatarGroupLayout;", "Landroid/widget/FrameLayout;", "", "Lcom/tencent/mm/plugin/finder/live/view/k2;", "options", "Loh5/f0;", "setClipConfigs", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveAvatarGroupLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f109407d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f109408e;

    /* renamed from: f, reason: collision with root package name */
    public final float f109409f;

    /* renamed from: g, reason: collision with root package name */
    public List f109410g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveAvatarGroupLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        int iSaveLayer = canvas.saveLayer(this.f109408e, null);
        vk5.f fVar = new vk5.f((vk5.g) vk5.d0.i(vk5.d0.n(new g4.u1(this), l2.f110082d), vk5.y.f384155d));
        int i16 = 0;
        while (fVar.hasNext()) {
            Object next = fVar.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            ImageView imageView = (ImageView) next;
            float width = imageView.getWidth() / 2.0f;
            canvas.translate(imageView.getLeft(), imageView.getTop());
            List list = this.f109410g;
            k2 k2Var = (k2) ((i16 < 0 || i16 > ph5.c0.h(list)) ? k2.f110062e : list.get(i16));
            k2 k2Var2 = k2.f110061d;
            Paint paint = this.f109407d;
            if (k2Var == k2Var2) {
                canvas.drawCircle(width, width, width, paint);
                imageView.draw(canvas);
            } else if (k2Var == k2.f110062e) {
                float width2 = imageView.getWidth();
                float height = imageView.getHeight();
                float f16 = this.f109409f;
                canvas.drawRoundRect(0.0f, 0.0f, width2, height, f16, f16, paint);
                imageView.draw(canvas);
            }
            canvas.translate(-imageView.getLeft(), -imageView.getTop());
            i16 = i17;
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f109408e.set(0.0f, 0.0f, i16, i17);
    }

    public final void setClipConfigs(List<? extends k2> options) {
        kotlin.jvm.internal.o.g(options, "options");
        this.f109410g = ph5.n0.v0(options);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAvatarGroupLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f109407d = paint;
        this.f109408e = new RectF();
        this.f109409f = com.tencent.mm.plugin.appbrand.ui.t5.a(context, 2);
        this.f109410g = ph5.p0.f327427d;
    }
}
