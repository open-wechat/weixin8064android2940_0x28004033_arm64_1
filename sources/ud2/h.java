package ud2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import md2.k4;

/* loaded from: classes3.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(h hVar, String str) {
        hVar.getClass();
        try {
            u2 u2Var = j.f372289f;
            int size = u2Var.size();
            k4.f304092a.M2("FinderLiveFansSpan", str + " cache Size:" + size);
            if (size > 0) {
                u2Var.c(-1);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveFansSpan-memoryTrim");
        }
    }

    public final Bitmap b(int i16) {
        u2 u2Var = j.f372289f;
        Object element = u2Var.get(Integer.valueOf(i16));
        if (element == null) {
            synchronized (u2Var) {
                element = u2Var.get(Integer.valueOf(i16));
                if (element == null) {
                    element = com.tencent.mm.sdk.platformtools.x.X(i16);
                    u2Var.put(Integer.valueOf(i16), element);
                    m2.j("FinderLiveFansSpan", "getFansIcon resId:" + i16, null);
                }
            }
        }
        kotlin.jvm.internal.o.f(element, "element");
        return (Bitmap) element;
    }
}
