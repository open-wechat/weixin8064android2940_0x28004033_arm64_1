package dt;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f215901d = new q1();

    public q1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        rs.b item = (rs.b) obj;
        ImageView icon = (ImageView) obj2;
        TextView title = (TextView) obj3;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(icon, "icon");
        kotlin.jvm.internal.o.g(title, "title");
        String string = title.getContext().getString(R.string.o3v);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        title.setText(string);
        return oh5.f0.f319900a;
    }
}
