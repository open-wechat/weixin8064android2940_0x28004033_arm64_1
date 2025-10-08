package pl3;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class p3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ol3.e f328282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f328283e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(ol3.e eVar, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f328282d = eVar;
        this.f328283e = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p3(this.f328282d, this.f328283e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p3 p3Var = (p3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ft4.f stateCenter;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        LinkedList linkedList = new LinkedList();
        ol3.e eVar = this.f328282d;
        boolean z16 = !wk5.n0.K(eVar.f320523b);
        r3 r3Var = this.f328283e;
        if (z16) {
            for (ad5 ad5Var : r3Var.f328300e) {
                String str = ad5Var.f394670e;
                boolean z17 = false;
                if (str != null && wk5.n0.y(str, eVar.f320523b, false)) {
                    z17 = true;
                }
                if (z17) {
                    linkedList.add(ad5Var);
                }
            }
        }
        BaseMvvmActivity baseMvvmActivityC3 = r3Var.C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.v(new ol3.c(linkedList));
        }
        return oh5.f0.f319900a;
    }
}
