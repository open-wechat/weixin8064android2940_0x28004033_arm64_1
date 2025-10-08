package fe4;

import android.R;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class j extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j f228422d = new j();

    public j() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        CharSequence text;
        String string2;
        CharSequence text2;
        View it = (View) obj;
        o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        TextView textView = (TextView) it.findViewById(R.id.title);
        String str = "";
        if (textView == null || (text2 = textView.getText()) == null || (string = text2.toString()) == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(",");
        TextView textView2 = (TextView) it.findViewById(R.id.summary);
        if (textView2 != null && (text = textView2.getText()) != null && (string2 = text.toString()) != null) {
            str = string2;
        }
        sb6.append(str);
        String string3 = sb6.toString();
        o.f(string3, "toString(...)");
        return string3;
    }
}
