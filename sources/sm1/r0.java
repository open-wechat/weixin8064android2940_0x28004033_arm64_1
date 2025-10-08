package sm1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r0 f357420d = new r0();

    public r0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.bvx);
        TextView textView2 = (TextView) view.findViewById(R.id.bvr);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.bvv);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(textView.getText());
        sb6.append(textView2.getText());
        kotlin.jvm.internal.o.d(viewGroup);
        MapExpandKt.visitChild(viewGroup, new q0(sb6));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
