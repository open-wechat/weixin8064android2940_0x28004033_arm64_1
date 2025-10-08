package u74;

import android.os.Bundle;
import b94.e2;
import b94.k2;
import com.tencent.mm.sdk.platformtools.m2;
import f74.u4;
import f74.v4;
import gf5.fz;
import gf5.kb0;

/* loaded from: classes9.dex */
public final class z extends i84.e {
    public z() {
        super(null);
    }

    @Override // i84.e, android.support.v4.media.session.o
    public void e(String str, Bundle bundle) {
        super.e(str, bundle);
    }

    @Override // android.support.v4.media.session.o
    public void f(long j16) {
        m2.j("MicroMsg.TingMediaSessionCallBack", "onSeekTo:" + j16, null);
        zs4.b.g(new w(this, j16));
    }

    @Override // android.support.v4.media.session.o
    public void g() {
        m2.j("MicroMsg.TingMediaSessionCallBack", "onSkipToNext", null);
        e2 e2VarM = m();
        kb0 kb0VarC = e2VarM != null ? v4.c(e2VarM) : null;
        if (kb0VarC == null) {
            m2.e("MicroMsg.TingMediaSessionCallBack", "onSkipToNext fail, tingItem is nil", null);
        } else {
            zs4.b.g(new x(u4.h(kb0VarC), kb0VarC, this));
        }
    }

    @Override // android.support.v4.media.session.o
    public void h() {
        m2.j("MicroMsg.TingMediaSessionCallBack", "onSkipToPrevious", null);
        e2 e2VarM = m();
        kb0 kb0VarC = e2VarM != null ? v4.c(e2VarM) : null;
        if (kb0VarC == null) {
            m2.e("MicroMsg.TingMediaSessionCallBack", "SkipToPrevious fail, tingItem is nil", null);
            return;
        }
        k2 k2Var = (k2) e2VarM;
        long jH = k2Var.h();
        StringBuilder sb6 = new StringBuilder("onSkipToPrevious listenId:");
        fz fzVarD = kb0VarC.d();
        sb6.append(fzVarD != null ? fzVarD.getListenId() : null);
        sb6.append(", title:");
        fz fzVarD2 = kb0VarC.d();
        sb6.append(fzVarD2 != null ? fzVarD2.getTitle() : null);
        sb6.append(", currentPos:");
        sb6.append(jH);
        sb6.append(", isMusic:");
        sb6.append(u4.g(kb0VarC));
        sb6.append(", type:");
        fz fzVarD3 = kb0VarC.d();
        sb6.append(fzVarD3 != null ? Integer.valueOf(fzVarD3.f240146e) : null);
        m2.j("MicroMsg.TingMediaSessionCallBack", sb6.toString(), null);
        zs4.b.g(new y(k2Var, u4.h(kb0VarC), kb0VarC, jH));
    }

    @Override // i84.e
    public g74.a l() {
        return g74.a.f236588e;
    }

    @Override // i84.e
    public e2 m() {
        return o74.r.f317237d.h0();
    }
}
