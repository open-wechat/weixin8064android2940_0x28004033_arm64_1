package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public final class t6 extends RelativeLayout implements ma5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f82011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(p5 p5Var, Context context) {
        super(context);
        this.f82011d = p5Var;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        p5 p5Var = this.f82011d;
        Bitmap bitmapZ0 = p5Var.Z0();
        if (bitmapZ0 != null) {
            canvas.drawBitmap(bitmapZ0, 0.0f, p5Var.I.getTop(), (Paint) null);
        }
        rd1.b bVar = p5Var.H;
        if (bVar == null || bVar.f344380w) {
            return true;
        }
        p5Var.G.draw(canvas);
        return true;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        p5 p5Var = this.f82011d;
        p5Var.f81873p0 = true;
        super.onMeasure(i16, i17);
        p5Var.f81873p0 = false;
    }

    @Override // android.view.View
    public boolean post(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        if (this.f82011d.w1(this, runnable)) {
            return true;
        }
        return super.post(runnable);
    }

    @Override // android.view.View
    public boolean postDelayed(Runnable runnable, long j16) {
        if (runnable == null) {
            return false;
        }
        if (this.f82011d.x1(this, runnable, j16)) {
            return true;
        }
        return super.postDelayed(runnable, j16);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        super.setBackgroundColor(i16);
    }
}
