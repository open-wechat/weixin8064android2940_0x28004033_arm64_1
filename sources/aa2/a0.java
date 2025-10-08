package aa2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ b0 f2004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(2);
        this.f2004d = b0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        TextView textView;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        b0 b0Var = this.f2004d;
        b0Var.getClass();
        if (zBooleanValue) {
            View viewT = b0Var.t();
            textView = viewT instanceof TextView ? (TextView) viewT : null;
            if (textView != null) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f));
                textView.setEnabled(true);
            }
        } else {
            View viewT2 = b0Var.t();
            textView = viewT2 instanceof TextView ? (TextView) viewT2 : null;
            if (textView != null) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
                textView.setEnabled(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
