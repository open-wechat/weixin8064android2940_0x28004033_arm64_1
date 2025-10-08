package xr;

import android.content.Context;
import com.tencent.mm.R;
import yr.j3;

@cv4.b
/* loaded from: classes3.dex */
public final class e extends bv4.w implements j3 {
    public oh5.l aa(Context context, float f16, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        float f17 = i16;
        float f18 = 4;
        float f19 = 2;
        float fA = ((f17 - (com.tencent.mm.plugin.appbrand.widget.recent.y.a(context) * f18)) - (f19 * f16)) / 3.0f;
        if (fA <= is4.a.f(context, R.dimen.f36462bl)) {
            f16 = is4.a.h(context, R.dimen.f36550dv);
            fA = ((f17 - (f18 * com.tencent.mm.plugin.appbrand.widget.recent.y.a(context))) - (f19 * f16)) / 3.0f;
        }
        float fA2 = ((f17 / 4.0f) - f16) - com.tencent.mm.plugin.appbrand.widget.recent.y.a(context);
        return new oh5.l(Float.valueOf(f16), Float.valueOf(fA2 + (fA - fA2)));
    }
}
