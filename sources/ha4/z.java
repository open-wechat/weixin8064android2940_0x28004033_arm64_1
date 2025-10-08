package ha4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rg0.j1;
import wq4.rc6;
import wq4.sf3;
import wq4.tf3;

/* loaded from: classes6.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f260372d;

    /* renamed from: e */
    public final /* synthetic */ String f260373e;

    /* renamed from: f */
    public final /* synthetic */ int f260374f;

    /* renamed from: g */
    public final /* synthetic */ String f260375g;

    /* renamed from: h */
    public final /* synthetic */ int f260376h;

    /* renamed from: i */
    public final /* synthetic */ String f260377i;

    /* renamed from: m */
    public final /* synthetic */ a0 f260378m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(String str, String str2, int i16, String str3, int i17, String str4, a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f260372d = str;
        this.f260373e = str2;
        this.f260374f = i16;
        this.f260375g = str3;
        this.f260376h = i17;
        this.f260377i = str4;
        this.f260378m = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f260372d, this.f260373e, this.f260374f, this.f260375g, this.f260376h, this.f260377i, this.f260378m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        sf3 sf3Var = new sf3();
        sf3Var.f409849d = 1;
        sf3Var.f409851f = this.f260372d;
        LinkedList linkedList = sf3Var.f409850e;
        rc6 rc6Var = new rc6();
        rc6Var.f408961f = this.f260373e;
        rc6Var.f408959d = this.f260374f;
        rc6Var.f408964i = this.f260375g;
        rc6Var.f408962g = this.f260376h;
        rc6Var.f408960e = this.f260377i;
        linkedList.add(rc6Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 631;
        lVar.f66576c = "/cgi-bin/micromsg-bin/gettranstext";
        lVar.f66574a = sf3Var;
        lVar.f66575b = new tf3();
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(lVar.a());
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new y(jVarA, this.f260378m, null), 1, null);
        }
        return oh5.f0.f319900a;
    }
}
