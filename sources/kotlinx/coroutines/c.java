package kotlinx.coroutines;

import java.util.ArrayList;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class c extends v2 {
    private volatile /* synthetic */ Object _disposer = null;

    /* renamed from: h, reason: collision with root package name */
    public final q f292799h;

    /* renamed from: i, reason: collision with root package name */
    public r1 f292800i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e f292801m;

    public c(e eVar, q qVar) {
        this.f292801m = eVar;
        this.f292799h = qVar;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        if (th6 != null) {
            r rVar = (r) this.f292799h;
            rVar.getClass();
            if (rVar.v(new d0(th6, false, 2, null), null, null) != null) {
                r rVar2 = (r) this.f292799h;
                rVar2.g(rVar2.resumeMode);
                d dVar = (d) this._disposer;
                if (dVar != null) {
                    dVar.d();
                    return;
                }
                return;
            }
            return;
        }
        if (e.f292825b.decrementAndGet(this.f292801m) == 0) {
            q qVar = this.f292799h;
            e1[] e1VarArr = this.f292801m.f292826a;
            ArrayList arrayList = new ArrayList(e1VarArr.length);
            for (e1 e1Var : e1VarArr) {
                arrayList.add(e1Var.c());
            }
            ((r) qVar).resumeWith(Result.m311constructorimpl(arrayList));
        }
    }

    public final void x(d dVar) {
        this._disposer = dVar;
    }
}
