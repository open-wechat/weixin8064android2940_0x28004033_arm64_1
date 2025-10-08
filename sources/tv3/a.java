package tv3;

import android.content.Context;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class a extends sv3.c {

    /* renamed from: f, reason: collision with root package name */
    public final GLViewContainer f367297f;

    public a(Context context, GLViewContainer gLViewContainer, sv3.b bVar) {
        super(context, bVar);
        this.f367297f = gLViewContainer;
        b();
    }

    @Override // sv3.c
    public void a(Rect rect) {
        SnsMethodCalculate.markStartTimeMs("addNewSprite", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.BaseGLAnimScene");
        qv3.c cVar = new qv3.c(this.f359372d);
        int iAbs = Math.abs(rect.right - rect.left);
        int iAbs2 = Math.abs(rect.top - rect.bottom);
        qv3.b bVar = new qv3.b(iAbs, iAbs2);
        ((FrameLayout.LayoutParams) bVar).leftMargin = rect.left;
        ((FrameLayout.LayoutParams) bVar).topMargin = rect.top;
        cVar.k(bVar);
        cVar.f(this.f359369a.f359362a);
        cVar.j(0.0f);
        this.f367297f.d(cVar);
        f(cVar, (iAbs / 2) + rect.left, rect.top + (iAbs2 / 2), iAbs, iAbs2);
        SnsMethodCalculate.markEndTimeMs("addNewSprite", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.BaseGLAnimScene");
    }

    @Override // sv3.c
    public void c() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.BaseGLAnimScene");
        synchronized (this) {
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseScene");
            this.f359373e.clear();
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.BaseScene");
        }
        GLViewContainer gLViewContainer = this.f367297f;
        gLViewContainer.getClass();
        SnsMethodCalculate.markStartTimeMs("removeAllViews", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        gLViewContainer.queueEvent(new qv3.e(gLViewContainer));
        SnsMethodCalculate.markEndTimeMs("removeAllViews", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.longTouchAd.gl.BaseGLAnimScene");
    }

    public abstract void f(qv3.c cVar, int i16, int i17, int i18, int i19);
}
