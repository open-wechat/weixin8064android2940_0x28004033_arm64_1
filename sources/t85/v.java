package t85;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.j0;
import ho4.k0;

/* loaded from: classes13.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public j0 f362418a;

    /* renamed from: b, reason: collision with root package name */
    public final ho4.f f362419b = new u();

    public final boolean a() {
        j0 j0Var = this.f362418a;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
        }
        j0 j0VarIg = ((k0) n0.c(k0.class)).ig(ho4.q.f263808c, this.f362419b);
        this.f362418a = j0VarIg;
        if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
            m2.j("MicroMsg.VoIPMPAudioFocus", "requestAudioFocus: gain focus", null);
            ((s95.o) n0.c(s95.o.class)).s6(false);
            return true;
        }
        m2.j("MicroMsg.VoIPMPAudioFocus", "requestAudioFocus: not gain focus", null);
        ((s95.o) n0.c(s95.o.class)).s6(true);
        return false;
    }
}
