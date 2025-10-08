package vj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;
import wq4.bs5;

/* loaded from: classes6.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f383423d;

    /* renamed from: e */
    public final /* synthetic */ boolean f383424e;

    /* renamed from: f */
    public final /* synthetic */ hi3.q f383425f;

    /* renamed from: g */
    public final /* synthetic */ int f383426g;

    /* renamed from: h */
    public final /* synthetic */ int f383427h;

    /* renamed from: i */
    public final /* synthetic */ int f383428i;

    /* renamed from: m */
    public final /* synthetic */ d f383429m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(boolean z16, hi3.q qVar, int i16, int i17, int i18, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f383424e = z16;
        this.f383425f = qVar;
        this.f383426g = i16;
        this.f383427h = i17;
        this.f383428i = i18;
        this.f383429m = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f383424e, this.f383425f, this.f383426g, this.f383427h, this.f383428i, this.f383429m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        Object objG2;
        di3.a aVar;
        long j16;
        long jIntValue;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f383423d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.f383424e) {
                hi3.q qVar = this.f383425f;
                if (qVar != null && qVar.f261974d) {
                    di3.e eVar = u.f383474l;
                    this.f383423d = 2;
                    eVar.getClass();
                    objG2 = kotlinx.coroutines.l.g(p1.f293216c, new di3.c(eVar, null, null), this);
                    if (objG2 == aVar2) {
                        return aVar2;
                    }
                    aVar = (di3.a) objG2;
                }
            }
            di3.e eVar2 = u.f383474l;
            int i17 = this.f383426g;
            int i18 = this.f383427h;
            int i19 = this.f383428i;
            d dVar = this.f383429m;
            hi3.m mVar = dVar.f383392b;
            Long l16 = new Long(dVar.f383391a);
            this.f383423d = 1;
            eVar2.getClass();
            objG = kotlinx.coroutines.l.g(p1.f293216c, new di3.b(i17, i18, i19, mVar, eVar2, l16, null, null), this);
            if (objG == aVar2) {
                return aVar2;
            }
            aVar = (di3.a) objG;
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            objG = obj;
            aVar = (di3.a) objG;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objG2 = obj;
            aVar = (di3.a) objG2;
        }
        if (aVar == null) {
            m2.j("ShootComposingTemplateManager", "getOrCreateRequestJob:load data failed", null);
            return f0.f319900a;
        }
        m2.j("ShootComposingTemplateManager", "getOrCreateRequestJob: maxAge: " + aVar.f211708b + " continue_flag: " + aVar.f211709c, null);
        Object obj2 = u.f383469g;
        boolean z16 = this.f383424e;
        d dVar2 = this.f383429m;
        hi3.q qVar2 = this.f383425f;
        int i26 = this.f383426g;
        synchronized (obj2) {
            if (z16) {
                bs5 bs5Var = aVar.f211712f;
                j16 = bs5Var != null ? bs5Var.f395903d : 0L;
            } else {
                j16 = dVar2.f383391a;
            }
            if (j16 != dVar2.f383391a) {
                m2.j("ShootComposingTemplateManager", "getOrCreateRequestJob: realTabId: " + j16 + ", cacheKey.tabId: " + dVar2.f383391a, null);
            }
            if (z16) {
                bs5 bs5Var2 = aVar.f211712f;
                String str = bs5Var2 != null ? bs5Var2.f395904e : null;
                if (str == null) {
                    str = "";
                }
                qVar2 = new hi3.q(j16, str, dVar2.f383392b, bs5Var2 != null && bs5Var2.f395906g == 3);
            } else {
                kotlin.jvm.internal.o.d(qVar2);
            }
            d dVar3 = new d(j16, dVar2.f383392b);
            ArrayList arrayList = aVar.f211707a;
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (hashSet.add(((hi3.o) obj3).f261957b)) {
                    arrayList2.add(obj3);
                }
            }
            Map map = u.f383470h;
            if (((HashMap) map).get(new Integer(i26)) == null) {
                ((HashMap) map).put(new Integer(i26), new HashMap());
            }
            boolean z17 = aVar.f211709c == 0;
            if (qVar2.f261974d) {
                jIntValue = System.currentTimeMillis();
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Integer num = new Integer(aVar.f211708b);
                if (!(num.intValue() != 0)) {
                    num = null;
                }
                jIntValue = jCurrentTimeMillis + ((num != null ? num.intValue() : 300) * 1000);
            }
            a aVar3 = new a(jIntValue, new b(qVar2, z16, n0.T0(arrayList2), aVar.f211710d, z17));
            Map map2 = (Map) ((HashMap) map).get(new Integer(i26));
            if (map2 != null) {
            }
            if (z16) {
                u.f383476n = aVar.f211713g;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("getOrCreateRequestJob: tabItem: ");
            sb6.append(qVar2);
            sb6.append(", reachEnd: ");
            sb6.append(z17);
            sb6.append(' ');
            m2.j("ShootComposingTemplateManager", sb6.toString(), null);
        }
        return f0.f319900a;
    }
}
