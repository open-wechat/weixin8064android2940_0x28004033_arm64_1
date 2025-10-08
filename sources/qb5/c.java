package qb5;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class c extends b {

    /* renamed from: h, reason: collision with root package name */
    public boolean f335421h;

    public c(int i16, int i17, ClickableSpan clickableSpan) {
        super(i16, i17, clickableSpan);
    }

    @Override // qb5.b
    public void b(Canvas canvas, TextPaint textPaint, List list) {
        a(list);
        if (this.f335421h) {
            int color = textPaint.getColor();
            int i16 = textPaint.bgColor;
            boolean zIsUnderlineText = textPaint.isUnderlineText();
            ((ClickableSpan) this.f335420g).updateDrawState(textPaint);
            textPaint.setColor(textPaint.bgColor);
            Iterator it = this.f335417d.iterator();
            while (it.hasNext()) {
                canvas.drawRect((RectF) it.next(), textPaint);
            }
            textPaint.setColor(color);
            textPaint.setUnderlineText(zIsUnderlineText);
            textPaint.bgColor = i16;
            this.f335421h = false;
        }
    }

    public void onClick(View view) {
        CharacterStyle characterStyle = this.f335420g;
        if (characterStyle != null) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }
}
