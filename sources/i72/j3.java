package i72;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import md2.k4;
import wq4.j35;
import wq4.mn1;
import wq4.ra;
import wq4.x6;
import zd2.c5;
import zd2.d4;

/* loaded from: classes3.dex */
public final class j3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f267796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f267797f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(m82.h hVar, Continuation continuation, di5.l lVar, m3 m3Var) {
        super(2, continuation);
        this.f267795d = hVar;
        this.f267796e = lVar;
        this.f267797f = m3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j3(this.f267795d, continuation, this.f267796e, this.f267797f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j3 j3Var = (j3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x6 x6Var;
        ra raVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        mn1 mn1Var = (mn1) ((m82.i) this.f267795d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePayMicControl", "requestPurchaseInfo success", null);
        if (mn1Var != null && (raVar = (ra) mn1Var.getCustom(2)) != null) {
            c5 c5Var = (c5) this.f267797f.business(c5.class);
            if (c5Var != null) {
                c5Var.f443639f = raVar.getDouble(0);
            }
            c5 c5Var2 = (c5) this.f267797f.business(c5.class);
            if (c5Var2 != null) {
                c5Var2.f443642i = (FinderJumpInfo) raVar.getCustom(1);
            }
        }
        if (k4.f304092a.B1() && mn1Var != null && (x6Var = (x6) mn1Var.getCustom(1)) != null) {
            c5 c5Var3 = (c5) this.f267797f.business(c5.class);
            if (c5Var3 != null) {
                c5Var3.f443639f = x6Var.getDouble(3);
            }
            c5 c5Var4 = (c5) this.f267797f.business(c5.class);
            if (c5Var4 != null) {
                c5Var4.f443642i = (FinderJumpInfo) x6Var.getCustom(5);
            }
            c5 c5Var5 = (c5) this.f267797f.business(c5.class);
            if (c5Var5 != null) {
                c5Var5.f443641h = (FinderJumpInfo) x6Var.getCustom(4);
            }
            HashMap map = new HashMap();
            List<xd2.p> list = ((d4) this.f267797f.business(d4.class)).f443698o;
            kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
            synchronized (list) {
                for (xd2.p pVar : list) {
                    kotlin.jvm.internal.o.b(map.get(pVar.f422719a), pVar);
                }
            }
            ((d4) this.f267797f.business(d4.class)).f443698o.clear();
            LinkedList<j35> list2 = x6Var.getList(2);
            kotlin.jvm.internal.o.f(list2, "getApplyed_audience_list(...)");
            for (j35 j35Var : list2) {
                m3 m3Var = this.f267797f;
                List list3 = ((d4) m3Var.business(d4.class)).f443698o;
                kotlin.jvm.internal.o.f(list3, "<get-linkMicUserList>(...)");
                kotlin.jvm.internal.o.d(j35Var);
                m3.N3(m3Var, list3, j35Var, map);
            }
            LinkedList<j35> list4 = x6Var.getList(1);
            kotlin.jvm.internal.o.f(list4, "getCur_in_mic_audience(...)");
            for (j35 j35Var2 : list4) {
                m3 m3Var2 = this.f267797f;
                List list5 = ((d4) m3Var2.business(d4.class)).f443698o;
                kotlin.jvm.internal.o.f(list5, "<get-linkMicUserList>(...)");
                kotlin.jvm.internal.o.d(j35Var2);
                xd2.p pVarN3 = m3.N3(m3Var2, list5, j35Var2, map);
                if (pVarN3.f422723e == 2) {
                    pVarN3.f422730l = 4;
                } else {
                    pVarN3.f422730l = 3;
                }
            }
        }
        di5.l lVar = this.f267796e;
        if (lVar != null) {
            lVar.invoke(mn1Var);
        }
        return oh5.f0.f319900a;
    }
}
