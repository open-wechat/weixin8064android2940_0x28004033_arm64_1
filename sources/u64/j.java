package u64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f370334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v64.a f370335f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar, long j16, v64.a aVar) {
        super(0);
        this.f370333d = rVar;
        this.f370334e = j16;
        this.f370335f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f370333d.f370352g, "seek firstPlayer:" + this.f370334e + " finished, isPlaying:" + this.f370335f.a(), null);
        if (this.f370335f.a()) {
            this.f370333d.f370361p = e.f370293e;
            this.f370333d.l();
        }
        return oh5.f0.f319900a;
    }
}
