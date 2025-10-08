package xk3;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public class h1 implements di5.l {
    public h1(i1 i1Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        StringBuilder sb6 = new StringBuilder();
        if (view != null && (view instanceof TextView)) {
            TextView textView = (TextView) view;
            if (textView.getText() != null) {
                sb6.append(textView.getText());
            }
        }
        return sb6.toString();
    }
}
