package ca3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f21321d;

    public p(q qVar) {
        this.f21321d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f21321d;
        boolean zG = qVar.a().g();
        boolean zI = qVar.a().i();
        m2.j("MicroMsg.Music.MusicBasePlayEngine", "stopMusicDelayRunnable, isStartPlayMusic:%b, isPlayingMusic:%b", Boolean.valueOf(zG), Boolean.valueOf(zI));
        if (!zG || zI) {
            return;
        }
        qVar.a().stopPlay();
    }
}
