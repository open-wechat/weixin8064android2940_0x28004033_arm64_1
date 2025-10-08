package qh;

/* loaded from: classes11.dex */
public final class d extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f336936b;

    public d(e eVar) {
        this.f336936b = eVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        e eVar = this.f336936b;
        eVar.f336938b.postDelayed(eVar.f336937a, eVar.f336939c);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        e eVar = this.f336936b;
        eVar.f336938b.removeCallbacks(eVar.f336937a);
    }
}
