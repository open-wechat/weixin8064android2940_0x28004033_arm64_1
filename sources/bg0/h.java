package bg0;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class h implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f15282a;

    public h(o oVar) {
        this.f15282a = oVar;
    }

    @Override // uf0.b
    public Object getData() {
        boolean zBa;
        vt2.b1 b1VarA = vt2.a1.a();
        boolean z16 = false;
        if (b1VarA != null) {
            zBa = ((com.tencent.mm.plugin.game.h0) b1VarA).Ba(a3.f181960a);
        } else {
            zBa = false;
        }
        boolean zB = o.b(this.f15282a, 8388608L);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        if (zBa && !zB && !zIsTeenMode) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
