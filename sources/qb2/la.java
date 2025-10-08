package qb2;

/* loaded from: classes3.dex */
public final class la extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f334597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(long j16) {
        super(0);
        this.f334597d = j16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("liveId:");
        sb6.append(this.f334597d);
        sb6.append(", looperIsFinished:");
        de deVar = nc.f334688d0;
        sb6.append(deVar != null ? Boolean.valueOf(deVar.f334274b) : null);
        return sb6.toString();
    }
}
