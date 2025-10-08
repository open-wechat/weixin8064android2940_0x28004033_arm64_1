package cp0;

/* loaded from: classes6.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f205087e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(pq0.r rVar, d dVar) {
        super(0);
        this.f205086d = rVar;
        this.f205087e = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        pq0.r rVar = this.f205086d;
        pq0.o oVar = rVar instanceof pq0.o ? (pq0.o) rVar : null;
        if (oVar != null) {
            float fZ = oVar.z() * 100;
            if (fZ < 0.0f) {
                fZ = 0.0f;
            }
            if (fZ > 100.0f) {
                fZ = 100.0f;
            }
            this.f205087e.setVolume(fZ);
        }
        return oh5.f0.f319900a;
    }
}
