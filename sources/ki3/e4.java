package ki3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes13.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f290019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f290020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r4 f290021f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(AudioCacheInfo audioCacheInfo, di5.a aVar, r4 r4Var) {
        super(2);
        this.f290019d = audioCacheInfo;
        this.f290020e = aVar;
        this.f290021f = r4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "cacheAudio callback success " + zBooleanValue, null);
        if (zBooleanValue) {
            this.f290019d.f146501m = true;
            this.f290020e.invoke();
            cj3.f fVar = this.f290021f.f290244e;
            if (fVar != null) {
                fVar.f24209b = c4.f289991d;
            }
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new d4(this.f290021f));
            r4.b(this.f290021f);
        }
        return oh5.f0.f319900a;
    }
}
