package u64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar) {
        super(1);
        this.f370339d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r64.a aVar;
        v64.a it = (v64.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = this.f370339d.f370352g;
        StringBuilder sb6 = new StringBuilder("onPlayFinished, mediaId:");
        s sVar = it.f379451h;
        sb6.append((sVar == null || (aVar = sVar.f370379h) == null) ? null : aVar.f342883s);
        m2.j(str, sb6.toString(), null);
        int iA = r.a(this.f370339d, it);
        m2.j(this.f370339d.f370352g, "onPlayFinished, status:" + this.f370339d.f370361p + ", playingPlayers.size:" + this.f370339d.f370356k.size() + ", playerMediaIndex:" + iA, null);
        if (iA == this.f370339d.f370360o.size() - 1) {
            m2.j(this.f370339d.f370352g, "onPlayFinished last media", null);
            r rVar = this.f370339d;
            rVar.m();
            rVar.e();
            rVar.f370362q = 0L;
            di5.a aVar2 = rVar.f370351f;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            if (rVar.f370364s && rVar.f370361p == e.f370293e) {
                m2.j(rVar.f370352g, "checkLoopStartOrPlayFinished loop to start", null);
                rVar.f370361p = e.f370292d;
                rVar.k();
            } else {
                m2.j(rVar.f370352g, "checkLoopStartOrPlayFinished now play is finished", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
