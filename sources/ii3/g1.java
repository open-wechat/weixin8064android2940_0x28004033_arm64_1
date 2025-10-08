package ii3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f270348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f270349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f270350f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var, di5.p pVar, AudioCacheInfo audioCacheInfo) {
        super(2);
        this.f270348d = h1Var;
        this.f270349e = pVar;
        this.f270350f = audioCacheInfo;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        h1 h1Var = this.f270348d;
        h1.a(h1Var);
        StringBuilder sb6 = new StringBuilder("cacheAudio callback ");
        sb6.append(zBooleanValue);
        sb6.append(", ");
        di5.p pVar = this.f270349e;
        sb6.append(pVar == null);
        m2.j("MicroMsg.StoryAudioManager", sb6.toString(), null);
        h1Var.f270362a.remove(Integer.valueOf(this.f270350f.f146496e));
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(zBooleanValue), str);
        }
        return oh5.f0.f319900a;
    }
}
