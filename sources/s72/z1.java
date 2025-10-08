package s72;

import android.content.Context;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.pa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import pp2.k9;
import wq4.al2;
import wq4.an0;
import wq4.jp1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f353509d;

    /* renamed from: e, reason: collision with root package name */
    public int f353510e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f353511f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b2 f353512g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ jp1 f353513h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f353514i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ FinderObject f353515m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ an0 f353516n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(b2 b2Var, jp1 jp1Var, Context context, FinderObject finderObject, an0 an0Var, Continuation continuation) {
        super(2, continuation);
        this.f353512g = b2Var;
        this.f353513h = jp1Var;
        this.f353514i = context;
        this.f353515m = finderObject;
        this.f353516n = an0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z1 z1Var = new z1(this.f353512g, this.f353513h, this.f353514i, this.f353515m, this.f353516n, continuation);
        z1Var.f353511f = obj;
        return z1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int integer;
        Object objO3;
        kotlinx.coroutines.x0 x0Var;
        al2 al2Var;
        kotlinx.coroutines.x0 x0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353510e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f353511f;
            int i17 = b2.f352804y;
            b2 b2Var = this.f353512g;
            b2Var.getClass();
            jp1 jp1Var = this.f353513h;
            if (ah0.v.z(jp1Var != null ? jp1Var.getLong(58) : 0L, 1L)) {
                integer = 0;
            } else {
                integer = ((jp1Var != null ? jp1Var.getInteger(38) : 0) <= 0 || jp1Var == null) ? b2.f352804y : jp1Var.getInteger(38);
            }
            k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(this.f353514i);
            al2 al2VarJ3 = k9VarWc != null ? ((jz) k9VarWc).J3() : null;
            jp1 jp1Var2 = this.f353513h;
            Context context = this.f353514i;
            FinderObject finderObject = this.f353515m;
            an0 an0Var = this.f353516n;
            int integer2 = jp1Var2.getInteger(38);
            if (integer > 0) {
                c75.s0 s0Var = b2Var.f369882d.f369890i;
                b2Var.f352819v = (s0Var == null || (x0Var2 = s0Var.f20430d) == null) ? null : kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.p1.f293216c, null, new t1(b2Var, jp1Var2, integer, context, finderObject, al2VarJ3, an0Var, integer2, null), 2, null);
            } else {
                b2Var.getClass();
            }
            b2Var.f352817t = kc.c();
            b2 b2Var2 = this.f353512g;
            jp1 jp1Var3 = this.f353513h;
            Context context2 = this.f353514i;
            FinderObject finderObject2 = this.f353515m;
            an0 an0Var2 = this.f353516n;
            int integer3 = jp1Var3.getInteger(38);
            this.f353511f = x0Var3;
            this.f353509d = al2VarJ3;
            this.f353510e = 1;
            al2 al2Var2 = al2VarJ3;
            objO3 = b2Var2.O3(false, jp1Var3, context2, finderObject2, al2VarJ3, an0Var2, integer3, this);
            if (objO3 == aVar) {
                return aVar;
            }
            x0Var = x0Var3;
            al2Var = al2Var2;
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            al2 al2Var3 = (al2) this.f353509d;
            x0Var = (kotlinx.coroutines.x0) this.f353511f;
            ResultKt.throwOnFailure(obj);
            al2Var = al2Var3;
            objO3 = obj;
        }
        v61 v61Var = (v61) objO3;
        if (v61Var == null) {
            return f0Var;
        }
        b2 b2Var3 = this.f353512g;
        Context context3 = this.f353514i;
        FinderObject finderObject3 = this.f353515m;
        jp1 jp1Var4 = this.f353513h;
        an0 an0Var3 = this.f353516n;
        this.f353511f = null;
        this.f353509d = null;
        this.f353510e = 2;
        return b2.M3(b2Var3, x0Var, v61Var, context3, finderObject3, al2Var, jp1Var4, an0Var3, this) == aVar ? aVar : f0Var;
    }
}
