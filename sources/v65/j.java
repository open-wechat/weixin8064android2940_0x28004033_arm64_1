package v65;

import android.graphics.Canvas;
import android.graphics.Rect;
import qq4.n;

/* loaded from: classes13.dex */
public class j extends f {
    @Override // v65.f
    public boolean e() {
        return false;
    }

    @Override // v65.f
    public Rect getAliveRect() {
        return super.getAliveRect().isEmpty() ? getBoardRect() : super.getAliveRect();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawColor(0);
        canvas.setMatrix(this.f379537e);
        ((n) getPresenter()).p(canvas);
    }
}
