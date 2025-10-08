package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import r53.i3;

/* loaded from: classes9.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f149004e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, Continuation continuation) {
        super(2, continuation);
        this.f149004e = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f149004e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        b0 b0Var;
        wl3.j jVar;
        Object objA;
        wl3.j jVar2;
        o3 o3VarFa;
        d3 d3VarN;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149003d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0 b0Var2 = this.f149004e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!b0Var2.f149028e) {
                    wl3.j jVar3 = b0Var2.f149030g;
                    if (jVar3 != null) {
                        jVar3.A3(b0Var2.f149029f);
                    }
                    return f0Var;
                }
                bm3.d dVar = new bm3.d(b0Var2.f149027d);
                this.f149003d = 1;
                b0Var = b0Var2;
                b0Var2 = null;
                try {
                    objA = ch0.h.a(dVar, 0L, null, this, 3, null);
                    if (objA == aVar) {
                        return aVar;
                    }
                } catch (ch0.j e16) {
                    e = e16;
                    b0Var.f149028e = false;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RingtoneExclusiveDataUIC", "GetAllFriendRingBackCgi failed: " + e.f23799g, null);
                    if (b0Var.f149027d == -1 && (jVar = b0Var.f149030g) != null) {
                        jVar.f393479i = kotlinx.coroutines.l.d(jVar.f393475e, null, null, new wl3.g(jVar, null), 3, null);
                    }
                    wl3.j jVar4 = b0Var.f149030g;
                    if (jVar4 != null) {
                        jVar4.A3(b0Var.f149029f);
                    }
                    return f0Var;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = obj;
                b0Var = b0Var2;
            }
            yq4.k kVar = (yq4.k) objA;
            b0Var.f149027d = -1L;
            b0Var.f149028e = kVar.f438764d;
            ArrayList arrayList = new ArrayList();
            LinkedList<yq4.i> Infos = kVar.f438765e;
            kotlin.jvm.internal.o.f(Infos, "Infos");
            for (yq4.i iVar : Infos) {
                long j16 = b0Var.f149027d;
                if (j16 == -1 || j16 > iVar.f438760g) {
                    b0Var.f149027d = iVar.f438760g;
                }
                String str = iVar.f438757d;
                if (str != null) {
                    i3 i3Var = (i3) rg0.j1.s(i3.class);
                    if ((i3Var == null || (o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) i3Var).fa()) == null || (d3VarN = o3VarFa.n(str, true)) == null) ? false : d3VarN.u2()) {
                        ArrayList arrayList2 = b0Var.f149029f;
                        if (!arrayList2.contains(str)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneExclusiveDataUIC", "ringtone username is ".concat(str), null);
                            arrayList2.add(str);
                            arrayList.add(new vl3.a(iVar));
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RingtoneExclusiveDataUIC", str.concat(" is not you friend"), null);
                }
            }
            wl3.j jVar5 = b0Var.f149030g;
            if (jVar5 != null) {
                jVar5.f393479i = kotlinx.coroutines.l.d(jVar5.f393475e, null, null, new wl3.d(jVar5, arrayList, null), 3, null);
            }
            if (!b0Var.f149028e && (jVar2 = b0Var.f149030g) != null) {
                jVar2.A3(b0Var.f149029f);
            }
            return f0Var;
        } catch (ch0.j e17) {
            e = e17;
            b0Var = b0Var2;
        }
    }
}
