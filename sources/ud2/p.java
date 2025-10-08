package ud2;

import android.graphics.drawable.Drawable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes3.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final r a() {
        return new r();
    }

    public final Drawable b(int i16, float f16) {
        u2 u2Var = q.f372340f;
        Object element = u2Var.get(Integer.valueOf(i16));
        if (element == null) {
            synchronized (u2Var) {
                element = u2Var.get(Integer.valueOf(i16));
                if (element == null) {
                    element = fv4.a.e(a3.f181964e, i16, f16 > 1.0f ? f16 : 1.0f);
                    u2Var.put(Integer.valueOf(i16), element);
                    m2.j("FinderLiveLevelImageSpan", "getLevelIcon resId:" + i16 + ",scale:" + f16, null);
                }
            }
        }
        kotlin.jvm.internal.o.f(element, "element");
        return (Drawable) element;
    }
}
