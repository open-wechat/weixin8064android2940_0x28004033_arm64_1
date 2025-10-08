package wh0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391955d;

    public f(p pVar) {
        this.f391955d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f391955d;
        pVar.R = true;
        pVar.U.c(30000L, 30000L);
        pVar.f();
        p.a(pVar);
        m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper start post destroy p2p", null);
    }
}
