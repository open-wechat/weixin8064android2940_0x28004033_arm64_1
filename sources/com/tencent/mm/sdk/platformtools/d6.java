package com.tencent.mm.sdk.platformtools;

import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes6.dex */
public final class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ITPPlayer f182032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a6 f182033e;

    public d6(ITPPlayer iTPPlayer, a6 a6Var) {
        this.f182032d = iTPPlayer;
        this.f182033e = a6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c6 c6Var;
        a6 a6Var = this.f182033e;
        ITPPlayer iTPPlayer = this.f182032d;
        try {
            if (iTPPlayer != null) {
                try {
                    iTPPlayer.stopAsync();
                } catch (Exception e16) {
                    m2.n("MicroMsg.PlaySoundNew", e16, "onCompletion release player error", new Object[0]);
                    c6Var = new c6(a6Var);
                }
            }
            if (iTPPlayer != null) {
                iTPPlayer.release();
            }
            c6Var = new c6(a6Var);
            zs4.b.g(c6Var);
        } catch (Throwable th6) {
            zs4.b.g(new c6(a6Var));
            throw th6;
        }
    }
}
