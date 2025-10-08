package q82;

import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f333642a;

    /* renamed from: b, reason: collision with root package name */
    public final a f333643b;

    /* renamed from: c, reason: collision with root package name */
    public b f333644c;

    /* renamed from: d, reason: collision with root package name */
    public final TXAudioEffectManager.AudioMusicParam f333645d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f333646e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f333647f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f333648g;

    public j(l lVar, String songUniqueId, a data) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        kotlin.jvm.internal.o.g(data, "data");
        this.f333648g = lVar;
        this.f333642a = songUniqueId;
        this.f333643b = data;
        int i16 = data.f333625a;
        TXAudioEffectManager.AudioMusicParam audioMusicParam = new TXAudioEffectManager.AudioMusicParam(i16, data.f333626b);
        audioMusicParam.publish = true;
        this.f333645d = audioMusicParam;
        lVar.f333650a.getAudioEffectManager().setMusicObserver(i16, new i(lVar, this));
    }

    public final void a() {
        this.f333647f = false;
        l lVar = this.f333648g;
        TXAudioEffectManager audioEffectManager = lVar.f333650a.getAudioEffectManager();
        a aVar = this.f333643b;
        audioEffectManager.stopPlayMusic(aVar.f333625a);
        lVar.f333650a.getAudioEffectManager().setMusicObserver(aVar.f333625a, null);
        b bVar = this.f333644c;
        String str = this.f333642a;
        if (bVar != null) {
            bVar.w1(str);
        }
        m2.j(lVar.f333654e, "onPlayBGMStop data.id " + aVar.f333625a + ", " + str, null);
    }

    public final void b() {
        this.f333647f = false;
        l lVar = this.f333648g;
        TXAudioEffectManager audioEffectManager = lVar.f333650a.getAudioEffectManager();
        a aVar = this.f333643b;
        audioEffectManager.pausePlayMusic(aVar.f333625a);
        b bVar = this.f333644c;
        String str = this.f333642a;
        if (bVar != null) {
            bVar.v0(str);
        }
        m2.j(lVar.f333654e, "onPlayBGMPause data.id " + aVar.f333625a + ", " + str, null);
    }

    public final void c() {
        this.f333647f = true;
        l lVar = this.f333648g;
        TXAudioEffectManager audioEffectManager = lVar.f333650a.getAudioEffectManager();
        a aVar = this.f333643b;
        long musicCurrentPosInMS = audioEffectManager.getMusicCurrentPosInMS(aVar.f333625a);
        lVar.f333650a.getAudioEffectManager().resumePlayMusic(aVar.f333625a);
        b bVar = this.f333644c;
        String str = this.f333642a;
        if (bVar != null) {
            bVar.X(str, musicCurrentPosInMS);
        }
        m2.j(lVar.f333654e, "onPlayBGMResumed data.id " + aVar.f333625a + ", " + str, null);
    }

    public final void d(int i16) {
        l lVar = this.f333648g;
        String str = lVar.f333654e;
        StringBuilder sb6 = new StringBuilder("setMusicLocalVolume: ");
        sb6.append(i16);
        sb6.append(" id: ");
        a aVar = this.f333643b;
        sb6.append(aVar.f333625a);
        m2.j(str, sb6.toString(), null);
        lVar.f333650a.getAudioEffectManager().setMusicPlayoutVolume(aVar.f333625a, i16);
    }

    public final void e(int i16) {
        this.f333648g.f333650a.getAudioEffectManager().setMusicPublishVolume(this.f333643b.f333625a, i16);
    }

    public final void f() {
        l lVar = this.f333648g;
        String str = lVar.f333654e;
        StringBuilder sb6 = new StringBuilder("startPlayMusic id: ");
        TXAudioEffectManager.AudioMusicParam audioMusicParam = this.f333645d;
        sb6.append(audioMusicParam.f27776id);
        m2.j(str, sb6.toString(), null);
        lVar.f333650a.getAudioEffectManager().startPlayMusic(audioMusicParam);
    }
}
