package dw4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y f216919d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.k9f);
        TextView textView2 = (TextView) it.findViewById(R.id.k7t);
        StringBuilder sb6 = new StringBuilder();
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(textView);
        sb6.append(eVar.f(textView));
        sb6.append(", ");
        kotlin.jvm.internal.o.d(textView2);
        sb6.append(eVar.f(textView2));
        return sb6.toString();
    }
}
