package a01;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rg0.j1;
import vh5.l;
import wq4.by4;
import wq4.cy4;

/* loaded from: classes.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ int f43d;

    /* renamed from: e */
    public final /* synthetic */ String f44e;

    /* renamed from: f */
    public final /* synthetic */ String f45f;

    /* renamed from: g */
    public final /* synthetic */ String f46g;

    /* renamed from: h */
    public final /* synthetic */ String f47h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, String str, String str2, String str3, String str4, Continuation continuation) {
        super(2, continuation);
        this.f43d = i16;
        this.f44e = str;
        this.f45f = str2;
        this.f46g = str3;
        this.f47h = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f43d, this.f44e, this.f45f, this.f46g, this.f47h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("doPolicyCgi isAgree:");
        int i16 = this.f43d;
        sb6.append(i16);
        sb6.append(" customInfo:");
        String str = this.f44e;
        sb6.append(str);
        sb6.append(" ticket:");
        String str2 = this.f45f;
        sb6.append(str2);
        sb6.append(" policyList:");
        String str3 = this.f46g;
        sb6.append(str3);
        sb6.append(" from:");
        sb6.append(this.f47h);
        m2.j("MicroMsg.Account.AccountComplianceReceiver", sb6.toString(), null);
        by4 by4Var = new by4();
        by4Var.f395980d = i16 == 1 ? 1 : 2;
        by4Var.f395981e = 1;
        by4Var.f395982f = str3;
        by4Var.f395983g = str2;
        by4Var.f395984h = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5280;
        lVar.f66576c = "/cgi-bin/micromsg-bin/policyagreementop";
        lVar.f66574a = by4Var;
        lVar.f66575b = new cy4();
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(lVar.a());
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new b(jVarA, this.f43d, this.f44e, this.f45f, this.f46g, null), 1, null);
        }
        return f0.f319900a;
    }
}
