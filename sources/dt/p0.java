package dt;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f215898d = new p0();

    public p0() {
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
        xn4.a aVarZ = item.f348870e.z();
        if (aVarZ != null) {
            title.setText(aVarZ.k());
            String headImgUrl = aVarZ.getHeadImgUrl();
            if (!(!wk5.n0.K(headImgUrl))) {
                headImgUrl = null;
            }
            if (headImgUrl != null) {
                fj0.a aVar = fj0.e.f229622b;
                ij0.f fVar = new ij0.f();
                fVar.f270468b = true;
                fVar.f270467a = true;
                aVar.c(headImgUrl, icon, fVar.a());
            }
        }
        return oh5.f0.f319900a;
    }
}
