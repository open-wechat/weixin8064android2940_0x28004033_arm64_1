package sg1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import r53.i3;

/* loaded from: classes7.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f355917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f355919f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f355920g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f355921h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x0 f355922i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f355923m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(long j16, boolean z16, long j17, ArrayList arrayList, x0 x0Var, long j18, Continuation continuation) {
        super(2, continuation);
        this.f355918e = j16;
        this.f355919f = z16;
        this.f355920g = j17;
        this.f355921h = arrayList;
        this.f355922i = x0Var;
        this.f355923m = j18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q0 q0Var = new q0(this.f355918e, this.f355919f, this.f355920g, this.f355921h, this.f355922i, this.f355923m, continuation);
        q0Var.f355917d = obj;
        return q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        gf5.t tVar;
        long j16;
        long j17;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f355917d;
        long jCurrentTimeMillis = this.f355918e;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        hh1.g gVar = new hh1.g();
        boolean z16 = this.f355919f;
        if (!z16) {
            gVar.c(this.f355920g, jCurrentTimeMillis);
            kotlinx.coroutines.y0.g(x0Var);
        }
        ArrayList usernames = this.f355921h;
        kotlin.jvm.internal.o.g(usernames, "usernames");
        HashMap map = new HashMap();
        Iterator it = usernames.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().q(str);
            kotlin.jvm.internal.o.d(str);
            kotlin.jvm.internal.o.d(d3VarQ);
            map.put(str, d3VarQ);
        }
        vc5.g.c("ConversationQueryHelper", "contact map size = " + map.size());
        ArrayList arrayList = new ArrayList();
        Cursor cursorB = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().B(usernames, 1, zf1.l.t(), "*");
        while (cursorB.moveToNext()) {
            try {
                p3 p3Var = new p3();
                p3Var.convertFrom(cursorB);
                String strL1 = p3Var.l1();
                kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
                d3 d3Var = (d3) map.get(p3Var.l1());
                Boolean bool = wk5.n0.y(strL1, ",", false) ? Boolean.FALSE : ((d3Var == null || !d3.C3(d3Var.l1())) && !d3.Q3(strL1)) ? Boolean.TRUE : Boolean.FALSE;
                if (bool.booleanValue()) {
                    arrayList.add(p3Var);
                }
            } finally {
            }
        }
        ai5.b.a(cursorB, null);
        vc5.g.c("ConversationQueryHelper", "Size of allConvList is " + arrayList.size());
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        x0 x0Var2 = this.f355922i;
        m2.j(x0Var2.f355972a, "[getAllConversationForUserNameAsync] allConvInfo = " + arrayList + ", size = " + arrayList.size(), null);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        long j18 = this.f355920g;
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            p3 p3Var2 = (p3) it5.next();
            kotlinx.coroutines.y0.g(x0Var);
            String strL12 = p3Var2.l1();
            kotlin.jvm.internal.o.f(strL12, "getUsername(...)");
            long j19 = j18;
            ArrayList arrayList3 = arrayList2;
            oh5.o oVarB = gVar.b(strL12, j19, jCurrentTimeMillis);
            long jLongValue = ((Number) oVarB.f319915d).longValue();
            long jLongValue2 = ((Number) oVarB.f319916e).longValue();
            ((Number) oVarB.f319917f).longValue();
            if (z16) {
                jLongValue = jLongValue2;
            }
            if (jLongValue <= 0) {
                j16 = j19;
                tVar = null;
                j17 = jCurrentTimeMillis;
            } else {
                tVar = new gf5.t();
                tVar.f244440d = p3Var2.l1();
                boolean[] zArr = tVar.f244445i;
                zArr[1] = true;
                j16 = j19;
                tVar.f244441e = j16;
                zArr[2] = true;
                j17 = jCurrentTimeMillis;
                tVar.f244442f = p3Var2.F0();
                zArr[3] = true;
                String strL13 = p3Var2.l1();
                ((o53.a) u0Var).getClass();
                tVar.f244444h = nt0.x1.f(strL13);
                zArr[5] = true;
                tVar.f244443g = jLongValue;
                zArr[4] = true;
            }
            if (tVar != null) {
                arrayList3.add(tVar);
            }
            j18 = j16;
            jCurrentTimeMillis = j17;
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = arrayList2;
        m2.j(x0Var2.f355972a, "[getAllConversationForUserNameAsync] convList size = " + arrayList4.size(), null);
        com.tencent.wechat.aff.migration.g gVar2 = x0Var2.f355973b;
        if (gVar2 != null) {
            gVar2.m(this.f355923m, arrayList4);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("callback");
        throw null;
    }
}
