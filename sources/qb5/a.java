package qb5;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class a extends b {
    @Override // qb5.b
    public void b(Canvas canvas, TextPaint textPaint, List list) {
        a(list);
        int color = textPaint.getColor();
        textPaint.setColor(((BackgroundColorSpan) this.f335420g).getBackgroundColor());
        Iterator it = this.f335417d.iterator();
        while (it.hasNext()) {
            canvas.drawRect((RectF) it.next(), textPaint);
        }
        textPaint.setColor(color);
    }
}
