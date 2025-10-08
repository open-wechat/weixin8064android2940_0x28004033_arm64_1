package xl;

import bv4.n0;
import com.tencent.mm.plugin.game.h0;
import com.tencent.mm.sdk.platformtools.a3;
import l44.a0;
import vt2.a1;
import vt2.b1;

/* loaded from: classes9.dex */
public class f implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f424588a;

    public f(n nVar) {
        this.f424588a = nVar;
    }

    @Override // xl.b
    public Object getData() {
        boolean zBa;
        b1 b1VarA = a1.a();
        boolean z16 = false;
        if (b1VarA != null) {
            zBa = ((h0) b1VarA).Ba(a3.f181960a);
        } else {
            zBa = false;
        }
        boolean zB = n.b(this.f424588a, 8388608L);
        boolean zIsTeenMode = ((a0) n0.c(a0.class)).isTeenMode();
        if (zBa && !zB && !zIsTeenMode) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
