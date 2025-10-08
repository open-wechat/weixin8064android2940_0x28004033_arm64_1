package rc2;

import com.tencent.mm.plugin.finder.live.view.ab;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.lx1;
import wq4.ma1;
import wq4.nt2;
import wq4.px1;
import wq4.z15;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f344304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344305e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f344306f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nt2 f344307g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(m82.h hVar, Continuation continuation, f0 f0Var, String str, nt2 nt2Var) {
        super(2, continuation);
        this.f344304d = hVar;
        this.f344305e = f0Var;
        this.f344306f = str;
        this.f344307g = nt2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f344304d, continuation, this.f344305e, this.f344306f, this.f344307g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        u uVar = (u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String string;
        String string2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ma1 ma1Var = (ma1) ((m82.i) this.f344304d).f303345b;
        f0 f0Var = this.f344305e;
        yk2.a aVar2 = f0Var.I;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        tb2.e eVarU2 = aVar2.U2();
        if (eVarU2 != null) {
            w62.c.b(w62.c.f389175a, eVarU2, 3, 7, this.f344306f, 0, 16, null);
        }
        if (f0.Q(f0Var)) {
            yk2.a aVar3 = f0Var.I;
            if (aVar3 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            lx1 lx1Var = new lx1();
            lx1Var.set(0, 7);
            px1 px1Var = new px1();
            LinkedList linkedList = new LinkedList();
            z15 z15Var = new z15();
            String str = this.f344306f;
            z15Var.set(2, str);
            z15Var.set(4, str);
            String str2 = "";
            nt2 nt2Var = this.f344307g;
            if (nt2Var == null || (string = nt2Var.getString(3)) == null) {
                string = "";
            }
            z15Var.set(1, string);
            if (nt2Var != null && (string2 = nt2Var.getString(0)) != null) {
                str2 = string2;
            }
            z15Var.set(0, str2);
            z15Var.set(5, ma1Var.getString(1));
            linkedList.add(z15Var);
            px1Var.set(0, linkedList);
            lx1Var.set(2, new com.tencent.mm.protobuf.g(px1Var.toByteArray()));
            yk2.a.p(aVar3, lx1Var, null, 2, null);
            f0Var.V().R();
        } else {
            f0Var.V().R();
            ((ab) ((oh5.n) f0Var.X).getValue()).T(7);
        }
        return oh5.f0.f319900a;
    }
}
