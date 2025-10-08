package mf1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f304733d;

    public d(h hVar) {
        this.f304733d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.BaseAudioManager", "dkbt post delay BLUETOOTH_SCO_CONNECTED ", null);
        pf1.c.c(this.f304733d.c());
    }
}
