package v65;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.t;
import gg5.w3;
import java.util.Map;
import kotlin.jvm.internal.o;
import qq4.n;
import qq4.q;

/* loaded from: classes13.dex */
public final class g extends f {
    public di5.a G;
    public boolean H;
    public float I;

    /* renamed from: J */
    public boolean f379556J;

    public g(Context context, q qVar) {
        super(context, qVar);
        this.I = 1.0f;
        this.f379539g = this.f379537e;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((n) getPresenter()).m()) {
            g(motionEvent);
        }
        ((n) getPresenter()).u(motionEvent);
        if (this.f379556J) {
            Map map = t.f204582a;
            try {
                w3.c("FileReaderXWeb", "setTouchEvent error, invalid param");
            } catch (Throwable th6) {
                w3.d("FileReaderXWeb", "setTouchEvent error", th6);
            }
        }
        return this.f379556J;
    }

    @Override // v65.f
    public boolean e() {
        return true;
    }

    @Override // v65.f
    public float getMinScale() {
        if (((n) getPresenter()).f().m() != gk.a.CROP_PHOTO) {
            return super.getMinScale();
        }
        int iWidth = getBoardRect().width() / getRawLayoutRect().width();
        int iHeight = getBoardRect().height() / getRawLayoutRect().height();
        if (iWidth <= iHeight) {
            iWidth = iHeight;
        }
        return iWidth * getCurScale();
    }

    @Override // v65.f
    public void h(MotionEvent event) {
        o.g(event, "event");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        Matrix matrix = this.f379539g;
        if (matrix != null) {
            this.f379537e.set(matrix);
            canvas.setMatrix(this.f379539g);
        } else {
            canvas.setMatrix(getMainMatrix());
        }
        Bitmap bitmap = ((n) getPresenter()).f339134f;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        ((n) getPresenter()).p(canvas);
        if (this.H) {
            this.H = false;
            di5.a aVar = this.G;
            if (aVar != null) {
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        m2.j("MicroMsg.MultiTalkBoardView", "onSizeChanged " + getRawLayoutRect().flattenToString() + ", " + i16 + ',' + i18, null);
        if (getRawLayoutRect() != null) {
            o.d(getRawLayoutRect());
            float fWidth = r1.width() * 1.0f;
            o.d(getRawLayoutRect());
            if (fWidth / r3.height() > (getWidth() * 1.0f) / getHeight()) {
                o.d(getRawLayoutRect());
                this.I = (getWidth() * 1.0f) / (r3.width() * 1.0f);
                getHeight();
                Rect rawLayoutRect = getRawLayoutRect();
                o.d(rawLayoutRect);
                rawLayoutRect.height();
            } else {
                o.d(getRawLayoutRect());
                this.I = (getHeight() * 1.0f) / (r3.height() * 1.0f);
                getWidth();
                Rect rawLayoutRect2 = getRawLayoutRect();
                o.d(rawLayoutRect2);
                rawLayoutRect2.width();
            }
        }
        invalidate();
    }

    public final void setEnableToResponseSlid(boolean z16) {
        this.f379556J = z16;
    }
}
