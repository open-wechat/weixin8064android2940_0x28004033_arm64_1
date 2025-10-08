package rt2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.xa;

/* loaded from: classes10.dex */
public interface b1 {
    TextView P1();

    default void n(String btnString, di5.a aVar, xa style) {
        kotlin.jvm.internal.o.g(btnString, "btnString");
        kotlin.jvm.internal.o.g(style, "style");
        TextView textViewP1 = P1();
        textViewP1.setVisibility(0);
        textViewP1.setText(btnString);
        textViewP1.setTextSize(0, is4.a.f(textViewP1.getContext(), R.dimen.f36376b));
        int iOrdinal = style.ordinal();
        if (iOrdinal != 17) {
            switch (iOrdinal) {
                case 11:
                    textViewP1.setBackgroundResource(R.drawable.f37873k2);
                    break;
                case 12:
                    textViewP1.setBackgroundResource(R.drawable.f37869jv);
                    textViewP1.setTextColor(is4.a.e(textViewP1.getContext(), R.color.f35675io));
                    break;
                case 13:
                    textViewP1.setBackgroundResource(fp.b.a() ? R.drawable.f37864jp : R.drawable.f37857jg);
                    textViewP1.setTextColor(is4.a.e(textViewP1.getContext(), R.color.f35992rm));
                    break;
            }
        } else {
            textViewP1.setBackgroundResource(R.drawable.f37867js);
            textViewP1.setTextColor(is4.a.d(textViewP1.getContext(), R.color.BW_100_Alpha_0_8));
        }
        textViewP1.setOnClickListener(new a1(aVar));
    }

    default void q0(String btnString) {
        kotlin.jvm.internal.o.g(btnString, "btnString");
        P1().setText(btnString);
    }

    default void q3(boolean z16) {
        P1().setEnabled(z16);
    }
}
