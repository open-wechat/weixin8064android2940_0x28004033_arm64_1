package rm1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f347107d = new x0();

    public x0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.byr);
        TextView textView2 = (TextView) view.findViewById(R.id.byo);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) textView.getText());
        sb6.append((Object) textView2.getText());
        return sb6.toString();
    }
}
