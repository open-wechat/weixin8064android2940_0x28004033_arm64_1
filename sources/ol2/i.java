package ol2;

import bv4.n0;
import c70.h3;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.performance.watchdogs.b0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes11.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f320484d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f320485e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f320486f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f320486f = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i iVar = new i(this.f320486f, continuation);
        iVar.f320485e = obj;
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f320484d;
        k kVar = this.f320486f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (x0) this.f320485e;
            ac5.n nVar = (ac5.n) n0.c(ac5.n.class);
            ac5.a collectWhat = kVar.f320489a;
            h hVar = h.f320483d;
            ll2.i iVar = (ll2.i) nVar;
            iVar.getClass();
            kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
            ll2.f fVar = new ll2.f(hVar);
            ml2.d dVar = iVar.f298694d;
            dVar.getClass();
            kVar.f320491c = new ml2.c(collectWhat, dVar, fVar);
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (x0) this.f320485e;
            ResultKt.throwOnFailure(obj);
        }
        while (y0.h(x0Var)) {
            ((c2) ((h3) n0.c(h3.class))).getClass();
            int i17 = b0.A.g().f19904y;
            ac5.b bVar = kVar.f320491c;
            if (bVar != null) {
                g gVar = new g(i17 / 1024.0f);
                ml2.c cVar = (ml2.c) bVar;
                ml2.d dVar2 = cVar.f305784b;
                dVar2.getClass();
                ac5.p uniqueTag = cVar.f305783a;
                kotlin.jvm.internal.o.g(uniqueTag, "uniqueTag");
                ac5.m calculator = cVar.f305785c;
                kotlin.jvm.internal.o.g(calculator, "calculator");
                if (uniqueTag.f2450a.f2440d || ml2.a.a(ml2.d.f305786d)) {
                    ml2.e eVar = dVar2.f305787a;
                    eVar.getClass();
                    m2.e("TraceWorker", "#collect uniqueTag=" + uniqueTag + " currentData=" + gVar, null);
                    Map map = eVar.f305791b;
                    List arrayList = (List) ((LinkedHashMap) map).get(uniqueTag);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(uniqueTag, arrayList);
                    }
                    arrayList.add(gVar);
                    if (arrayList.size() >= 1800) {
                        ll2.e.a(dVar2, calculator, uniqueTag, false, 4, null);
                    }
                }
            }
            this.f320485e = x0Var;
            this.f320484d = 1;
            if (j1.b(60000L, this) == aVar) {
                return aVar;
            }
        }
        return f0.f319900a;
    }
}
