package jd4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f279394d;

    public g(i iVar) {
        this.f279394d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f279394d;
        long j16 = iVar.f279413r;
        boolean z16 = x8.f182599a;
        if (System.currentTimeMillis() - j16 > 300000 && !iVar.f279412q) {
            iVar.f279415t = new ae0.a();
        }
        ae0.a aVar = iVar.f279415t;
        if (aVar != null) {
            iVar.f279412q = true;
            iVar.f279409n = aVar.b() > 0 ? aVar.b() - iVar.f279409n : 0L;
            iVar.f279410o = aVar.a() > 0 ? aVar.a() - iVar.f279410o : 0L;
            iVar.f279411p = aVar.c() > 0 ? aVar.c() - iVar.f279411p : 0L;
            m2.j("MicroMsg.VoIPProfileReport", "current profile latest gpu info  is gl:" + iVar.f279409n + " egl:" + iVar.f279410o + " gfx:" + iVar.f279411p, null);
        }
        iVar.f279415t = null;
    }
}
