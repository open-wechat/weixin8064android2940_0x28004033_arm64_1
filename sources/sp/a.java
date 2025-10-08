package sp;

import android.graphics.RectF;
import android.text.Spannable;
import com.tencent.mm.smiley.q0;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f357774a = new a();

    public final RectF a(MMNeat7extView textView) {
        kotlin.jvm.internal.o.g(textView, "textView");
        rb5.a layout = textView.getLayout();
        CharSequence charSequenceA = textView.a();
        q0 q0Var = null;
        Spannable spannable = charSequenceA instanceof Spannable ? (Spannable) charSequenceA : null;
        if (layout != null && spannable != null) {
            int i16 = 0;
            Object[] spans = spannable.getSpans(0, spannable.length(), q0.class);
            kotlin.jvm.internal.o.f(spans, "getSpans(...)");
            q0[] q0VarArr = (q0[]) spans;
            int length = q0VarArr.length;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                q0 q0Var2 = q0VarArr[i16];
                if (q0Var2.f182858e) {
                    q0Var = q0Var2;
                    break;
                }
                i16++;
            }
            if (q0Var != null) {
                return q0Var.f182861h;
            }
        }
        return new RectF();
    }
}
