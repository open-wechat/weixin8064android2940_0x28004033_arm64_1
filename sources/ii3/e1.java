package ii3;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class e1 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f270342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f270343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r64.a f270344f;

    public e1(h1 h1Var, di5.p pVar, r64.a aVar) {
        this.f270342d = h1Var;
        this.f270343e = pVar;
        this.f270344f = aVar;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        h1.a(this.f270342d);
        m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] onFinish, mediaId:" + str + ", ret:" + i16, null);
        di5.p pVar = this.f270343e;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(i16 == 0), this.f270344f.f342884t);
        }
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        h1.a(this.f270342d);
        m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] onProgress, mediaId:" + str + ", offset:" + j16 + ", total:" + j17, null);
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        h1.a(this.f270342d);
        m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] onDataAvailable, mediaId:" + str + ", offset:" + j16 + ", length:" + j17, null);
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
        h1.a(this.f270342d);
        m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] onM3U8Ready, mediaId:" + str, null);
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        h1.a(this.f270342d);
        m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] onMoovReady, mediaId:" + str + ", offset:" + j16 + ", length:" + j17, null);
    }
}
