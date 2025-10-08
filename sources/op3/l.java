package op3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import wk5.n0;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f321344d = new l();

    public l() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.hsx);
        CharSequence text = textView != null ? textView.getText() : null;
        TextView textView2 = (TextView) it.findViewById(R.id.qqs);
        CharSequence text2 = textView2 != null ? textView2.getText() : null;
        if (text2 == null || n0.K(text2)) {
            return String.valueOf(text);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) text);
        sb6.append(',');
        sb6.append((Object) text2);
        return sb6.toString();
    }
}
