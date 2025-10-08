package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f149195e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f149195e = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f149195e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149194d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        x0 x0Var = this.f149195e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                bm3.e eVar = new bm3.e(x0Var.f149205g, x0Var.f149204f + 1);
                this.f149194d = 1;
                objA = ch0.h.a(eVar, 0L, null, this, 3, null);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = obj;
            }
            yq4.n nVar = (yq4.n) objA;
            x0Var.f149203e = nVar.f438782d;
            ArrayList arrayList = new ArrayList();
            boolean z16 = x0Var.f149204f == -1;
            LinkedList<yq4.l> Infos = nVar.f438783e;
            kotlin.jvm.internal.o.f(Infos, "Infos");
            for (yq4.l lVar : Infos) {
                int i17 = x0Var.f149204f;
                if (i17 == -1 || i17 < lVar.f438769e) {
                    x0Var.f149204f = lVar.f438769e;
                }
                arrayList.add(lVar);
            }
            x0Var.f149202d = arrayList;
            if (z16) {
                AppCompatActivity activity = x0Var.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                vl3.l lVar2 = ((g) d05.z.f207384a.a(activity).a(g.class)).f149074d;
                lVar2.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataViewModel", "clearDataSource", null);
                ((kotlinx.coroutines.flow.p2) lVar2.f384340d).e(new q80.s0(null, 1));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = x0Var.f149202d.iterator();
            while (it.hasNext()) {
                yq4.n0 n0Var = ((yq4.l) it.next()).f438768d;
                if (n0Var != null) {
                    arrayList2.add(new vl3.g(n0Var));
                }
            }
            return f0Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RingtoneFinderAuthorDataUIC", "GetFinderAuthorRingBack failed: " + e16.getMessage(), null);
            x0Var.f149203e = false;
            x0Var.f149202d = new ArrayList();
            AppCompatActivity activity2 = x0Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((g) d05.z.f207384a.a(activity2).a(g.class)).B3();
            return f0Var;
        }
    }
}
