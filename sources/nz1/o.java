package nz1;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.c25;

/* loaded from: classes7.dex */
public class o extends LinkMovementMethod {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c25 f315568a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315569b;

    public o(FaceDetectConfirmUI faceDetectConfirmUI, c25 c25Var) {
        this.f315569b = faceDetectConfirmUI;
        this.f315568a = c25Var;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            int x16 = (int) ((motionEvent.getX() - textView.getTotalPaddingLeft()) + textView.getScrollX());
            int y16 = (int) ((motionEvent.getY() - textView.getTotalPaddingTop()) + textView.getScrollY());
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y16), x16);
            if (((ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class)).length > 0) {
                c25 c25Var = this.f315568a;
                if (x8.K0(c25Var.f396102e)) {
                    m2.e("MicroMsg.FaceDetectConfirmUI", "promptInfo url is null", null);
                } else {
                    FaceDetectConfirmUI.K6(this.f315569b, c25Var.f396102e);
                }
                return true;
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
