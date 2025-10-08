package wk0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f392735d;

    public p(u uVar) {
        this.f392735d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f392735d;
        if (uVar.f392747h) {
            return;
        }
        uVar.f392747h = true;
        m2.j("MicroMsg.MagicSclViewCoverLogic", "CoverLogic, removeCoverFromScl, remove cover when surface update", null);
        uVar.b(false);
        u.a(uVar, "removeCoverFromScl");
    }
}
