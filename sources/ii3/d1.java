package ii3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class d1 implements s64.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f270313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f270314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r64.a f270315c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f270316d;

    public d1(h1 h1Var, String str, r64.a aVar, di5.p pVar) {
        this.f270313a = h1Var;
        this.f270314b = str;
        this.f270315c = aVar;
        this.f270316d = pVar;
    }

    @Override // s64.w
    public void a(int i16, dm.n nVar) {
        r64.a aVar = this.f270315c;
        String str = this.f270314b;
        h1 h1Var = this.f270313a;
        if (i16 == 0) {
            h1.a(h1Var);
            m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] start stream download ringtone success, mediaId:" + str + ", path:" + aVar.f342884t, null);
            return;
        }
        di5.p pVar = this.f270316d;
        if (i16 != 1) {
            h1.a(h1Var);
            m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] start cacheAudio onStart " + str + " fail: " + i16, null);
            if (pVar != null) {
                pVar.invoke(Boolean.FALSE, null);
                return;
            }
            return;
        }
        h1.a(h1Var);
        m2.j("MicroMsg.StoryAudioManager", "[cacheAudio] start stream download ringtone success, hit cache, mediaId:" + str + ", path:" + aVar.f342884t, null);
        if (pVar != null) {
            pVar.invoke(Boolean.TRUE, aVar.f342884t);
        }
    }

    @Override // s64.w
    public void b(int i16, dm.n nVar, dm.g gVar) {
        h1.a(this.f270313a);
        StringBuilder sb6 = new StringBuilder("[cacheAudio] onStop, mediaId:");
        sb6.append(this.f270314b);
        sb6.append(", ret:");
        sb6.append(i16);
        sb6.append(", sceneResult:");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : null);
        m2.j("MicroMsg.StoryAudioManager", sb6.toString(), null);
        di5.p pVar = this.f270316d;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, null);
        }
    }
}
