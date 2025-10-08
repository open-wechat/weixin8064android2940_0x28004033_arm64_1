package y62;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iv f430487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qp2.f f430488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(m82.h hVar, Continuation continuation, iv ivVar, qp2.f fVar) {
        super(2, continuation);
        this.f430486d = hVar;
        this.f430487e = ivVar;
        this.f430488f = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dv(this.f430486d, continuation, this.f430487e, this.f430488f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        dv dvVar = (dv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dvVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f430486d).f303333b;
        iv ivVar = this.f430487e;
        String str = ivVar.f430932m;
        StringBuilder sb6 = new StringBuilder("showAlertDialog cgi failed. ");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23798f) : null);
        sb6.append(", ");
        ch0.j jVar2 = aVar2.f303331a;
        sb6.append(jVar2 != null ? new Integer(jVar2.f23797e) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        this.f430488f.b();
        tw4.u7.makeText(ivVar.B3(), ivVar.B3().getString(R.string.dgq), 0).show();
        return oh5.f0.f319900a;
    }
}
