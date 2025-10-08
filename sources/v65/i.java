package v65;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import qq4.n;
import qq4.q;

/* loaded from: classes13.dex */
public final class i extends f {
    public final String G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, q presenter) {
        super(context, presenter);
        o.g(context, "context");
        o.g(presenter, "presenter");
        this.G = "MicroMsg.StickerBoardView";
        Rect rect = ((n) presenter).f339130b.f383237f;
        this.f379537e.reset();
        this.f379540h.set(0, 0, rect.right - rect.left, rect.bottom - rect.top);
    }

    @Override // v65.f
    public void a() {
    }

    @Override // v65.f
    public boolean e() {
        return false;
    }

    @Override // v65.f
    public Rect getAliveRect() {
        Rect aliveRect;
        String str;
        if (super.getAliveRect().isEmpty()) {
            aliveRect = getBoardRect();
            str = "getBoardRect(...)";
        } else {
            aliveRect = super.getAliveRect();
            str = "getAliveRect(...)";
        }
        o.f(aliveRect, str);
        return aliveRect;
    }

    @Override // v65.f
    public void i() {
        super.i();
        if (this.f379547r != null) {
            Rect rect = ((n) getPresenter()).f339130b.f383237f;
            Matrix matrix = this.f379537e;
            matrix.reset();
            this.f379540h.set(0, 0, rect.right - rect.left, rect.bottom - rect.top);
            matrix.postTranslate(rect.left, rect.top);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j(this.G, "onAttachedToWindow: ", null);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j(this.G, "onDetachedFromWindow: ", null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        canvas.drawColor(0);
        canvas.save();
        Bitmap bitmap = ((n) getPresenter()).f339134f;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        canvas.restore();
        ((n) getPresenter()).p(canvas);
    }

    @Override // v65.f, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (((n) getPresenter()).m()) {
            g(motionEvent);
        }
        return ((n) getPresenter()).u(motionEvent) || ((n) getPresenter()).f339136h;
    }
}
