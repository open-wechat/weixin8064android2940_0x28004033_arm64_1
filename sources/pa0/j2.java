package pa0;

import f74.a5;
import f74.u4;
import gf5.fz;
import gf5.kb0;
import vj.o8;

/* loaded from: classes9.dex */
public final class j2 implements a5 {

    /* renamed from: a */
    public final /* synthetic */ k2 f325988a;

    public j2(k2 k2Var) {
        this.f325988a = k2Var;
    }

    @Override // f74.a5
    public void a(int i16, kb0 kb0Var) {
        fz fzVarD;
        StringBuilder sb6 = new StringBuilder("tingDiscoverEntry MusicPlayerEvent.callback event: ");
        sb6.append(i16);
        sb6.append(", listenId: ");
        sb6.append((kb0Var == null || (fzVarD = kb0Var.d()) == null) ? null : fzVarD.getListenId());
        sb6.append(", title: ");
        sb6.append(kb0Var != null ? u4.j(kb0Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingDiscoverEntryService", sb6.toString(), null);
        k2 k2Var = this.f325988a;
        if (i16 == 1 || i16 == 2) {
            k2.aa(k2Var, o8.f383260e, kb0Var);
            return;
        }
        if (i16 != 3) {
            if (i16 != 5) {
                if (i16 != 6) {
                    if (i16 != 11 && i16 != 12) {
                        return;
                    }
                }
            }
            k2Var.f326001d = null;
            k2Var.sa(o8.f383259d, false, null);
            return;
        }
        k2.aa(k2Var, o8.f383261f, kb0Var);
    }
}
