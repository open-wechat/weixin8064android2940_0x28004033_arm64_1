package h5;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f259112d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        o.g(view, "view");
        Object tag = view.getTag(R.id.p29);
        if (tag instanceof f) {
            return (f) tag;
        }
        return null;
    }
}
