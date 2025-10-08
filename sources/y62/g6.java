package y62;

import android.animation.ObjectAnimator;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class g6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f430705d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f430706e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f430707f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f430708g;

    public g6(TextView textView, j7 j7Var, long j16, boolean z16) {
        this.f430705d = textView;
        this.f430706e = j7Var;
        this.f430707f = j16;
        this.f430708g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y45.n nVar;
        TextView textView = this.f430705d;
        textView.setPadding(0, textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        int width = textView.getWidth();
        f0Var.f292775d = width;
        oh5.f0 f0Var2 = null;
        j7 j7Var = this.f430706e;
        if (width == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "txtView.width is 0, measure now", null);
            textView.measure(0, 0);
            f0Var.f292775d = textView.getMeasuredWidth();
        }
        boolean z16 = f0Var.f292775d > j7.O3(j7Var);
        if (f0Var.f292775d > 0) {
            int iO3 = j7.O3(j7Var) - f0Var.f292775d;
            if (iO3 < 0) {
                iO3 = 0;
            }
            textView.setPadding(iO3 / 2, textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
        }
        textView.setScrollX(0);
        textView.setTranslationX(0.0f);
        ObjectAnimator objectAnimator = j7Var.f430974p0;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = j7Var.f430974p0;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "[checkAndLaunchScrollAnim] textViewWidth:" + f0Var.f292775d + ", " + j7.O3(j7Var) + ", txtView.scrollX:" + textView.getScrollX() + ", txtView.translationX:" + textView.getTranslationX(), null);
        if (z16) {
            int iMeasureText = (int) textView.getPaint().measureText(j7Var.f430992x1);
            CharSequence text = textView.getText();
            String str = ((Object) text) + j7Var.f430992x1 + ((Object) text);
            if (text instanceof SpannedString) {
                y45.n[] nVarArr = (y45.n[]) ((Spanned) text).getSpans(0, text.length(), y45.n.class);
                if (!(!(nVarArr.length == 0))) {
                    nVarArr = null;
                }
                if (nVarArr != null && (nVar = (y45.n) ph5.z.Q(nVarArr, 0)) != null) {
                    y45.n nVar2 = new y45.n(nVar.getDrawable(), 1);
                    SpannedString spannedString = (SpannedString) text;
                    int spanStart = spannedString.getSpanStart(nVar);
                    int spanEnd = spannedString.getSpanEnd(nVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(nVar2, spanStart, spanEnd, 34);
                    spannableStringBuilder.setSpan(new y45.n(nVar.getDrawable(), 1), spanStart + text.length() + j7Var.f430992x1.length(), spanEnd + text.length() + j7Var.f430992x1.length(), 34);
                    textView.setText(spannableStringBuilder);
                    textView.invalidate();
                    f0Var2 = oh5.f0.f319900a;
                }
                if (f0Var2 == null) {
                    textView.setText(str);
                }
            } else {
                textView.setText(str);
            }
            int[] iArr = new int[2];
            iArr[0] = 0;
            int iO32 = ((f0Var.f292775d * 2) - j7.O3(j7Var)) + iMeasureText;
            iArr[1] = iO32 >= 0 ? iO32 : 0;
            j7Var.f430974p0 = ObjectAnimator.ofInt(textView, "scrollX", iArr);
            ObjectAnimator objectAnimator3 = j7Var.f430974p0;
            if (objectAnimator3 != null) {
                objectAnimator3.setDuration(this.f430707f);
            }
            ObjectAnimator objectAnimator4 = j7Var.f430974p0;
            if (objectAnimator4 != null) {
                objectAnimator4.setInterpolator(new LinearInterpolator());
            }
            j7 j7Var2 = this.f430706e;
            ObjectAnimator objectAnimator5 = j7Var2.f430974p0;
            if (objectAnimator5 != null) {
                objectAnimator5.addListener(new f6(j7Var2, this.f430708g, f0Var, iMeasureText, this.f430707f, this.f430705d));
            }
            ObjectAnimator objectAnimator6 = j7Var.f430974p0;
            if (objectAnimator6 != null) {
                objectAnimator6.start();
            }
        }
    }
}
