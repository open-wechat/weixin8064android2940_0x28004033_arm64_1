package dt;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f215891d = new n0();

    public n0() {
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
        xn4.h hVar = item.f348870e;
        xn4.r rVarB = hVar.B();
        if (rVarB != null) {
            title.setText(hVar.getString(hVar.f329097d + 0));
            String strO = rVarB.o();
            if (!(!wk5.n0.K(strO))) {
                strO = null;
            }
            if (strO != null) {
                fj0.a aVar = fj0.e.f229622b;
                ij0.f fVar = new ij0.f();
                fVar.f270468b = true;
                fVar.f270467a = true;
                aVar.c(strO, icon, fVar.a());
            }
        }
        return oh5.f0.f319900a;
    }
}
