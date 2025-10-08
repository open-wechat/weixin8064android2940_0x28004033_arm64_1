package e32;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes6.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public static final int a(d0 d0Var, boolean z16, float f16) {
        o32.g gVar;
        d0Var.getClass();
        if (z16) {
            a20 a20Var = a20.f118939a;
            gVar = (o32.g) ((oh5.n) a20.f119185q6).getValue();
        } else {
            a20 a20Var2 = a20.f118939a;
            gVar = (o32.g) ((oh5.n) a20.f119200r6).getValue();
        }
        float fIntValue = ((Number) gVar.p()).intValue();
        a20 a20Var3 = a20.f118939a;
        return (int) ((fIntValue * ((Number) ((o32.g) ((oh5.n) a20.f119215s6).getValue()).p()).floatValue()) / f16);
    }
}
