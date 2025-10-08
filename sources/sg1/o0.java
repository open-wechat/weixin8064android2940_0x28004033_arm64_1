package sg1;

import com.tencent.mm.storage.p3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f355891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355892e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f355893f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f355894g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f355895h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f355896i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(long j16, boolean z16, long j17, x0 x0Var, long j18, Continuation continuation) {
        super(2, continuation);
        this.f355892e = j16;
        this.f355893f = z16;
        this.f355894g = j17;
        this.f355895h = x0Var;
        this.f355896i = j18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o0 o0Var = new o0(this.f355892e, this.f355893f, this.f355894g, this.f355895h, this.f355896i, continuation);
        o0Var.f355891d = obj;
        return o0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o0 o0Var = (o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        gf5.t tVar;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f355891d;
        long jCurrentTimeMillis = this.f355892e;
        long j17 = 0;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        hh1.g gVar = new hh1.g();
        boolean z16 = this.f355893f;
        if (!z16) {
            gVar.c(this.f355894g, jCurrentTimeMillis);
            kotlinx.coroutines.y0.g(x0Var);
        }
        Collection collectionA = hh1.i.f261624a.a();
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        ArrayList arrayList = (ArrayList) collectionA;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        long j18 = this.f355894g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p3 p3Var = (p3) it.next();
            kotlinx.coroutines.y0.g(x0Var);
            String strL1 = p3Var.l1();
            kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
            long j19 = j18;
            oh5.o oVarB = gVar.b(strL1, j18, jCurrentTimeMillis);
            long jLongValue = ((Number) oVarB.f319915d).longValue();
            long jLongValue2 = ((Number) oVarB.f319916e).longValue();
            ((Number) oVarB.f319917f).longValue();
            if (z16) {
                jLongValue = jLongValue2;
            }
            if (jLongValue <= j17) {
                tVar = null;
                j16 = j19;
            } else {
                tVar = new gf5.t();
                tVar.f244440d = p3Var.l1();
                boolean[] zArr = tVar.f244445i;
                zArr[1] = true;
                j16 = j19;
                tVar.f244441e = j16;
                zArr[2] = true;
                tVar.f244442f = p3Var.F0();
                zArr[3] = true;
                String strL12 = p3Var.l1();
                ((o53.a) u0Var).getClass();
                tVar.f244444h = nt0.x1.f(strL12);
                zArr[5] = true;
                tVar.f244443g = jLongValue;
                zArr[4] = true;
            }
            if (tVar != null) {
                arrayList2.add(tVar);
            }
            j18 = j16;
            j17 = 0;
        }
        com.tencent.wechat.aff.migration.g gVar2 = this.f355895h.f355973b;
        if (gVar2 != null) {
            gVar2.S(this.f355896i, arrayList2);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("callback");
        throw null;
    }
}
