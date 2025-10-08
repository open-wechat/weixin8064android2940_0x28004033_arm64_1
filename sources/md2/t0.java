package md2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f304195d;

    /* renamed from: e */
    public final /* synthetic */ Context f304196e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304197f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(m82.h hVar, Continuation continuation, Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(2, continuation);
        this.f304195d = hVar;
        this.f304196e = context;
        this.f304197f = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f304195d, continuation, this.f304196e, this.f304197f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t0 t0Var = (t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f304195d).f303333b;
        StringBuilder sb6 = new StringBuilder("[checkGiftLegalArgeement] cgi failed\uff0c errcode:");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23798f) : null);
        sb6.append("\uff0c errType:");
        ch0.j jVar2 = aVar2.f303331a;
        sb6.append(jVar2 != null ? new Integer(jVar2.f23797e) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        if (j4.f304079a.E()) {
            u7.makeText(this.f304196e, "cgi failed", 0).show();
        }
        this.f304197f.t();
        return oh5.f0.f319900a;
    }
}
