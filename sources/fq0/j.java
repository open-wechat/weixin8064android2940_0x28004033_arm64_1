package fq0;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f232744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f232745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar, a aVar) {
        super(0);
        this.f232744d = rVar;
        this.f232745e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f232744d.t4().R3() && this.f232745e.getSelectedTabPage() == zo0.e.f446465e) {
            r rVar = this.f232744d;
            d05.e.launchUI$default(rVar, null, null, new i(rVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
