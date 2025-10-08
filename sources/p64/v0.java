package p64;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class v0 extends LinkMovementMethod {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f325472a;

    public v0(di5.a aVar) {
        this.f325472a = aVar;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        di5.a aVar;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (textView != null && ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 0))) {
            float x16 = motionEvent.getX();
            float totalPaddingLeft = (x16 - textView.getTotalPaddingLeft()) + textView.getScrollX();
            float y16 = (motionEvent.getY() - textView.getTotalPaddingTop()) + textView.getScrollY();
            Layout layout = textView.getLayout();
            kotlin.jvm.internal.o.f(layout, "getLayout(...)");
            if (layout.getOffsetForHorizontal(layout.getLineForVertical((int) y16), totalPaddingLeft) >= textView.getText().length()) {
                if (numValueOf == null || numValueOf.intValue() != 1 || (aVar = this.f325472a) == null) {
                    return false;
                }
                aVar.invoke();
                return false;
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
