package vd1;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recent.y;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {
    public b(i iVar) {
    }

    public final float a(RecyclerView recyclerView, float f16, int i16, int i17, int i18, int i19) {
        float fA;
        float fH;
        o.g(recyclerView, "recyclerView");
        float f17 = i16;
        float f18 = 4;
        float f19 = 2;
        float fA2 = ((f17 - (y.a(recyclerView.getContext()) * f18)) - (f19 * f16)) / 3.0f;
        if (fA2 <= is4.a.f(recyclerView.getContext(), R.dimen.f36462bl)) {
            fH = is4.a.h(recyclerView.getContext(), R.dimen.f36550dv);
            fA = ((f17 - (f18 * y.a(recyclerView.getContext()))) - (f19 * fH)) / 3.0f;
        } else {
            fA = fA2;
            fH = f16;
        }
        float f26 = f17 / 4.0f;
        float fA3 = y.a(recyclerView.getContext());
        float f27 = (f26 - fH) - fA3;
        float f28 = fA - f27;
        float f29 = (f26 - f28) - fA3;
        float f36 = fA - f29;
        float f37 = (f26 - f36) - fA3;
        float f38 = fA - f37;
        while (recyclerView.getItemDecorationCount() > 0) {
            recyclerView.S0(0);
        }
        recyclerView.N(new a(i18, i17, i19, fH, f27, f28, f29, f36, f37, f38, fH));
        return fH;
    }
}
