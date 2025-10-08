package xp1;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.ArrowKeyMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class f extends ArrowKeyMovementMethod {

    /* renamed from: a, reason: collision with root package name */
    public static f f425797a;

    @Override // android.text.method.ArrowKeyMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            int totalPaddingLeft = x16 - textView.getTotalPaddingLeft();
            int totalPaddingTop = y16 - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            t[] tVarArr = (t[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal + 1, t.class);
            if (scrollX < vp1.q.b() && tVarArr.length != 0 && action == 0) {
                t tVar = tVarArr[0];
                tVar.b(textView, spannable, motionEvent, tVar);
            }
        }
        return false;
    }
}
