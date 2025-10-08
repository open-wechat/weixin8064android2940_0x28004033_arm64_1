package qh;

/* loaded from: classes11.dex */
public final class n implements com.tencent.matrix.lifecycle.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f336956d;

    public n(o oVar) {
        this.f336956d = oVar;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        o oVar = this.f336956d;
        oVar.f336957a.removeCallbacks(oVar.f336958b);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        o oVar = this.f336956d;
        oVar.f336957a.postDelayed(oVar.f336958b, oVar.f336959c.f336966g);
    }
}
