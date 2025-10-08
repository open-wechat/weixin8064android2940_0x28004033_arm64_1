package x1;

import a2.z;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import v1.t;

/* loaded from: classes12.dex */
public abstract class p {
    public static t a(t tVar, d2.c painter, boolean z16, v1.d dVar, o2.p pVar, float f16, z zVar, int i16, Object obj) {
        v1.d alignment;
        o2.p contentScale;
        boolean z17 = (i16 & 2) != 0 ? true : z16;
        if ((i16 & 4) != 0) {
            int i17 = v1.d.f377760a;
            alignment = v1.a.f377751d;
        } else {
            alignment = dVar;
        }
        if ((i16 & 8) != 0) {
            int i18 = o2.p.f316027a;
            contentScale = o2.o.f316022d;
        } else {
            contentScale = pVar;
        }
        float f17 = (i16 & 16) != 0 ? 1.0f : f16;
        z zVar2 = (i16 & 32) != 0 ? null : zVar;
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(painter, "painter");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        boolean z18 = f3.f6243a;
        return tVar.p(new o(painter, z17, alignment, contentScale, f17, zVar2, e3.f6234d));
    }
}
