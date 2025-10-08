package jd4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f279393d;

    public f(i iVar) {
        this.f279393d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ae0.a aVar = new ae0.a();
        i iVar = this.f279393d;
        iVar.f279415t = aVar;
        iVar.f279409n = aVar.b();
        iVar.f279410o = aVar.a();
        iVar.f279411p = aVar.c();
        boolean z16 = x8.f182599a;
        iVar.f279413r = System.currentTimeMillis();
        m2.j("MicroMsg.VoIPProfileReport", "current profile gpu init info is gl:" + iVar.f279409n + " egl:" + iVar.f279410o + " gfx:" + iVar.f279411p, null);
        iVar.f279415t = null;
        ((nd4.i) iVar.f279414s.getValue()).c();
    }
}
