package io0;

import bv4.n0;
import com.tencent.mm.mj_publisher.finder.movie_composing.audio.services.MJAudioChannels3aInterface;
import com.tencent.mm.plugin.voip.model.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import kb0.r;
import lb0.n;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    public MJAudioChannels3aInterface f271467a;

    public final void a() {
        MJAudioChannels3aInterface mJAudioChannels3aInterface = this.f271467a;
        if (mJAudioChannels3aInterface != null) {
            mJAudioChannels3aInterface.destroy();
        }
        this.f271467a = null;
        m2.j("AudioDenoise3AHelper", "destroy 3aInterface", null);
    }

    public final r6 b() {
        StringBuilder sb6 = new StringBuilder(1024);
        ((r) ((n) n0.c(n.class))).getClass();
        t1 t1Var = t1.f166754a;
        t1Var.d();
        ((r) ((n) n0.c(n.class))).getClass();
        t1Var.b(sb6);
        r6 r6Var = new r6(sb6.toString());
        if (r6Var.m() && r6Var.z() > 0) {
            return r6Var;
        }
        m2.e("AudioDenoise3AHelper", "initVoipAudioModelRes: modesFile error", null);
        return null;
    }
}
