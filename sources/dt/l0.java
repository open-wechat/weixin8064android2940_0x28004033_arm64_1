package dt;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f215883d = new l0();

    public l0() {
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
        xn4.k kVarW = item.f348870e.w();
        if (kVarW != null) {
            title.setText(kVarW.getTitle());
            String thumbUrl = kVarW.getThumbUrl();
            if (!(!wk5.n0.K(thumbUrl))) {
                thumbUrl = null;
            }
            if (thumbUrl != null) {
                fj0.a aVar = fj0.e.f229622b;
                ij0.f fVar = new ij0.f();
                fVar.f270468b = true;
                fVar.f270467a = true;
                aVar.c(thumbUrl, icon, fVar.a());
            }
        }
        return oh5.f0.f319900a;
    }
}
