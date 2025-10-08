package he2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes3.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(d dVar, String str) {
        dVar.getClass();
        try {
            u2 u2Var = k.f260836j;
            int size = u2Var.size();
            u2 u2Var2 = k.f260837k;
            int size2 = u2Var2.size();
            m2.j("AnimConfig", str + " flashLight cache Size:" + size + ",floatCover cache Size:" + size2 + '!', null);
            if (size > 0) {
                u2Var.c(-1);
            }
            if (size2 > 0) {
                u2Var2.c(-1);
            }
            dVar.b(null);
        } catch (Exception e16) {
            j42.c.a(e16, "AnimConfig-memoryTrim");
        }
    }

    public final void b(k kVar) {
        StringBuilder sb6 = new StringBuilder("saveAnimConfig from ");
        k kVar2 = k.f260838l;
        sb6.append(kVar2 != null ? kVar2.f260839a : null);
        sb6.append(" to ");
        sb6.append(kVar != null ? kVar.f260839a : null);
        sb6.append('!');
        m2.j("AnimConfig", sb6.toString(), null);
        k.f260838l = kVar;
    }
}
