package wk0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f392739d;

    public t(u uVar) {
        this.f392739d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f392739d;
        if (uVar.f392747h) {
            return;
        }
        uVar.f392747h = true;
        m2.j("MicroMsg.MagicSclViewCoverLogic", "CoverLogic, removeCoverForce, remove cover when timeout", null);
        uVar.b(false);
        u.a(uVar, "removeCoverForce");
    }
}
