package xk3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class g1 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i1 f424475d;

    public g1(i1 i1Var) {
        this.f424475d = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        View viewFindViewById = view.findViewById(R.id.jly);
        TextView textView = (TextView) view.findViewById(android.R.id.title);
        TextView textView2 = (TextView) view.findViewById(android.R.id.summary);
        StringBuilder sb6 = new StringBuilder();
        if (textView != null && textView.getText() != null) {
            sb6.append(textView.getText());
        }
        if (textView2 != null && textView2.getText() != null) {
            sb6.append(textView2.getText());
        }
        i1 i1Var = this.f424475d;
        if (viewFindViewById != null && viewFindViewById.getTag() != null) {
            if (viewFindViewById.getTag().equals("radio_on")) {
                sb6.append(",");
                sb6.append(i1Var.getString(R.string.g6m));
            }
            if (viewFindViewById.getTag().equals("radio_off")) {
                sb6.append(",");
                sb6.append(i1Var.getString(R.string.kkx));
            }
        }
        sb6.append(i1Var.getString(R.string.apw));
        return sb6.toString();
    }
}
