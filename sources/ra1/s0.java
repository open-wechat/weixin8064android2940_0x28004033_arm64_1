package ra1;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f343797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f343798e;

    public s0(TextView textView, f1 f1Var) {
        this.f343797d = textView;
        this.f343798e = f1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int lineEnd;
        String strConcat;
        TextView textView = this.f343797d;
        int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
        TextPaint paint = textView.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        f1 f1Var = this.f343798e;
        StaticLayout staticLayout = new StaticLayout(f1Var.f343737a, paint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (staticLayout.getLineCount() <= 0) {
            m2.s("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "getFirstLineEndPos, lineCount(" + staticLayout.getLineCount() + ") is illegal", null);
            lineEnd = 0;
        } else {
            lineEnd = staticLayout.getLineEnd(0);
        }
        if (!(1 <= lineEnd && lineEnd <= f1Var.f343737a.length())) {
            textView.setText(f1Var.f343740d);
            return;
        }
        if (lineEnd == f1Var.f343737a.length()) {
            strConcat = f1Var.f343737a;
        } else {
            String strSubstring = f1Var.f343737a.substring(0, lineEnd - 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            strConcat = strSubstring.concat("\u2026");
        }
        textView.setText(strConcat + '\n' + f1Var.f343738b);
    }
}
