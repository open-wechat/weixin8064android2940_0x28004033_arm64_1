package com.tencent.mm.plugin.scanner.ui.scangoods.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.plugin.scanner.model.ScanPoint;
import eo3.b;
import eo3.c;
import eo3.e;
import eo3.f;
import eo3.g;
import eo3.k;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB#\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanAnimationDotsView;", "Landroid/view/View;", "Leo3/f;", "", "duration", "Loh5/f0;", "setDuration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ScanAnimationDotsView extends View implements f {

    /* renamed from: d, reason: collision with root package name */
    public g f150287d;

    /* renamed from: e, reason: collision with root package name */
    public int f150288e;

    /* renamed from: f, reason: collision with root package name */
    public int f150289f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanAnimationDotsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // eo3.f
    public void a() {
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        g gVar = this.f150287d;
        if (gVar != null) {
            Iterator it = ((b) gVar).f222488g.iterator();
            while (it.hasNext()) {
                k kVar = (k) ((e) it.next());
                if (kVar.f222522m) {
                    int i16 = kVar.f222518i;
                    for (int i17 = 0; i17 < i16; i17++) {
                        ScanPoint scanPoint = (ScanPoint) n0.Y(kVar.f222519j, i17);
                        if (scanPoint == null) {
                            break;
                        }
                        canvas.drawCircle(scanPoint.getX(), scanPoint.getY(), kVar.f222511b, kVar.f222514e);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f150288e == getMeasuredWidth() && this.f150289f == getMeasuredHeight()) {
            return;
        }
        this.f150288e = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f150289f = measuredHeight;
        g gVar = this.f150287d;
        if (gVar != null) {
            int i18 = this.f150288e;
            b bVar = (b) gVar;
            bVar.f222489h = i18;
            bVar.f222490i = measuredHeight;
            Iterator it = bVar.f222488g.iterator();
            while (it.hasNext()) {
                ((k) ((e) it.next())).a(i18, measuredHeight, false);
            }
        }
    }

    public void setDuration(long j16) {
        g gVar = this.f150287d;
        if (gVar != null) {
            b bVar = (b) gVar;
            bVar.f222487f = j16;
            Iterator it = bVar.f222488g.iterator();
            while (it.hasNext()) {
                ((k) ((e) it.next())).f222523n = j16;
            }
        }
    }

    @Override // eo3.f
    public void startAnimation() {
        g gVar = this.f150287d;
        if (gVar != null) {
            gVar.startAnimation();
        }
    }

    @Override // eo3.f
    public void stopAnimation() {
        g gVar = this.f150287d;
        if (gVar != null) {
            gVar.stopAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanAnimationDotsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f150287d = new c(context, this);
    }
}
