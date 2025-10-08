package com.tencent.mm.plugin.mv.ui.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import cc4.a;
import ib3.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/widget/MvFrameListView;", "Landroid/view/View;", "", "value", "i", "I", "getDrawStart", "()I", "setDrawStart", "(I)V", "drawStart", "m", "getDrawEnd", "setDrawEnd", "drawEnd", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MvFrameListView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f143183d;

    /* renamed from: e, reason: collision with root package name */
    public a f143184e;

    /* renamed from: f, reason: collision with root package name */
    public i f143185f;

    /* renamed from: g, reason: collision with root package name */
    public q2 f143186g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f143187h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int drawStart;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int drawEnd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvFrameListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        Paint paint = new Paint();
        this.f143183d = paint;
        this.f143187h = new Rect();
        this.drawStart = -1;
        this.drawEnd = -1;
        paint.setAntiAlias(true);
        setBackgroundColor(385875967);
    }

    public final int getDrawEnd() {
        return this.drawEnd;
    }

    public final int getDrawStart() {
        return this.drawStart;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r22) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.widget.MvFrameListView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int iWidth = this.f143187h.width();
        a aVar = this.f143184e;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iWidth * (aVar != null ? aVar.f22827a : 0), 1073741824), i17);
    }

    public final void setDrawEnd(int i16) {
        this.drawEnd = i16;
        invalidate();
    }

    public final void setDrawStart(int i16) {
        this.drawStart = i16;
        invalidate();
    }
}
