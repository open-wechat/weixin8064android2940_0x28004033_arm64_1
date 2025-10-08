package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;
import r53.i3;
import rg0.j1;
import wq4.jl;
import wq4.nr3;

/* loaded from: classes4.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f89192d;

    /* renamed from: e, reason: collision with root package name */
    public int f89193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb3.c f89194f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f89195g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h2 f89196h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(qb3.c cVar, c cVar2, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f89194f = cVar;
        this.f89195g = cVar2;
        this.f89196h = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f89194f, this.f89195g, this.f89196h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qb3.d dVar;
        jl jlVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f89193e;
        c cVar = this.f89195g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dVar = new qb3.d(this.f89194f);
            int i17 = bl1.c.f16915a;
            int i18 = cVar.f89198e;
            this.f89192d = dVar;
            this.f89193e = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            new bl1.a(i18).j().K(new bl1.b(nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            dVar = (qb3.d) this.f89192d;
            ResultKt.throwOnFailure(obj);
        }
        nr3 nr3Var = (nr3) obj;
        int i19 = 0;
        if (nr3Var == null) {
            dVar.f335203b = false;
        } else {
            dVar.f335203b = nr3Var.f405946e == 1;
            ArrayList arrayList = new ArrayList();
            o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
            LinkedList<jl> linkedList = nr3Var.f405945d;
            if (linkedList != null) {
                for (jl jlVar2 : linkedList) {
                    d3 d3VarN = o3VarFa.n(jlVar2.f402500g, true);
                    if ((cVar.f89197d == 1 && d3VarN.p2()) || (cVar.f89197d == 0 && d3VarN.q2())) {
                        arrayList.add(new a(jlVar2, false, dVar.f335203b));
                    }
                }
            }
            if ((!arrayList.isEmpty()) && !dVar.f335203b) {
                arrayList.add(new a(new jl(), true, dVar.f335203b));
            }
            ArrayList arrayList2 = dVar.f335204c;
            arrayList2.addAll(arrayList);
            a aVar2 = (a) n0.i0(arrayList2);
            if (aVar2 != null && (jlVar = aVar2.f89189d) != null) {
                i19 = jlVar.f402499f;
            }
            cVar.f89198e = i19;
        }
        this.f89192d = null;
        this.f89193e = 2;
        if (this.f89196h.emit(dVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
