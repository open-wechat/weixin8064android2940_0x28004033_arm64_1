package fw;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import gw.f;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d extends LinkMovementMethod {

    /* renamed from: a, reason: collision with root package name */
    public c f233902a;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final fw.c a(android.widget.TextView r3, android.text.Spannable r4, android.view.MotionEvent r5) {
        /*
            r2 = this;
            float r0 = r5.getX()
            int r0 = (int) r0
            int r1 = r3.getTotalPaddingLeft()
            int r0 = r0 - r1
            int r1 = r3.getScrollX()
            int r0 = r0 + r1
            float r5 = r5.getY()
            int r5 = (int) r5
            int r1 = r3.getTotalPaddingTop()
            int r5 = r5 - r1
            int r1 = r3.getScrollY()
            int r5 = r5 + r1
            android.text.Layout r3 = r3.getLayout()
            int r5 = r3.getLineForVertical(r5)
            float r0 = (float) r0
            int r3 = r3.getOffsetForHorizontal(r5, r0)
            java.lang.Class<fw.c> r5 = fw.c.class
            java.lang.Object[] r3 = r4.getSpans(r3, r3, r5)
            fw.c[] r3 = (fw.c[]) r3
            r4 = 0
            if (r3 == 0) goto L41
            int r5 = r3.length
            r0 = 1
            if (r5 != 0) goto L3c
            r5 = r0
            goto L3d
        L3c:
            r5 = r4
        L3d:
            r5 = r5 ^ r0
            if (r5 != r0) goto L41
            goto L42
        L41:
            r0 = r4
        L42:
            if (r0 == 0) goto L47
            r3 = r3[r4]
            goto L48
        L47:
            r3 = 0
        L48:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fw.d.a(android.widget.TextView, android.text.Spannable, android.view.MotionEvent):fw.c");
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        c cVar;
        o.g(widget, "widget");
        o.g(buffer, "buffer");
        o.g(event, "event");
        int action = event.getAction();
        if (action == 0) {
            c cVarA = a(widget, buffer, event);
            if (cVarA != null) {
                this.f233902a = cVarA;
                ((f) cVarA).f256442h = true;
                Selection.setSelection(buffer, buffer.getSpanStart(cVarA), buffer.getSpanEnd(cVarA));
            }
        } else if (action != 2) {
            c cVar2 = this.f233902a;
            if (cVar2 != null) {
                o.d(cVar2);
                ((f) cVar2).f256442h = false;
                super.onTouchEvent(widget, buffer, event);
                this.f233902a = null;
            }
            Selection.removeSelection(buffer);
        } else {
            c cVarA2 = a(widget, buffer, event);
            if (cVarA2 != null && (cVar = this.f233902a) != null && cVarA2 != cVar) {
                o.d(cVar);
                ((f) cVar).f256442h = false;
                this.f233902a = null;
                Selection.removeSelection(buffer);
            }
        }
        return true;
    }
}
