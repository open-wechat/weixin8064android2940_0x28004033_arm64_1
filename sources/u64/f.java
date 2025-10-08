package u64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r rVar) {
        super(0);
        this.f370300d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        r64.a aVar;
        r rVar;
        di5.p pVar;
        if ((!this.f370300d.f370356k.isEmpty()) && this.f370300d.f370361p == e.f370293e) {
            s sVar = ((v64.a) this.f370300d.f370356k.getFirst()).f379451h;
            if (sVar != null && (aVar = sVar.f370379h) != null && (pVar = (rVar = this.f370300d).f370350e) != null) {
                pVar.invoke(Long.valueOf(rVar.f370362q), aVar);
            }
        } else {
            m2.j(this.f370300d.f370352g, "not callback progress", null);
        }
        return oh5.f0.f319900a;
    }
}
