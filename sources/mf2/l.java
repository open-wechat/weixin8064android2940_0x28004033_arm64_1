package mf2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import nt0.kc;

/* loaded from: classes2.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public long f304802d;

    /* renamed from: e */
    public int f304803e;

    /* renamed from: f */
    public /* synthetic */ Object f304804f;

    /* renamed from: g */
    public final /* synthetic */ FinderMemberFanListUI f304805g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderMemberFanListUI finderMemberFanListUI, Continuation continuation) {
        super(2, continuation);
        this.f304805g = finderMemberFanListUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f304805g, continuation);
        lVar.f304804f = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long jC;
        Object objJ;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f304803e;
        FinderMemberFanListUI finderMemberFanListUI = this.f304805g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f304804f;
            m2.j("Finder.FinderTabUIC", "CgiFutureTask", null);
            jC = kc.c();
            AppCompatActivity context = finderMemberFanListUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            k kVar = new k(((jz) d05.z.f207384a.a(context).a(jz.class)).J3(), finderMemberFanListUI);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            rp2.a aVar2 = new rp2.a(kVar, (q2) f7257e.get(p2.f293217d), null, 4, null);
            this.f304802d = jC;
            this.f304803e = 1;
            objJ = iq1.l.j(aVar2, false, this, 1, null);
            if (objJ == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j16 = this.f304802d;
            ResultKt.throwOnFailure(obj);
            jC = j16;
            objJ = obj;
        }
        m2.j("Finder.FinderTabUIC", "CgiFutureTask:" + (kc.c() - jC), null);
        kotlinx.coroutines.l.d(finderMemberFanListUI.f114467q, null, null, new j((com.tencent.mm.modelbase.f) objJ, finderMemberFanListUI, null), 3, null);
        return oh5.f0.f319900a;
    }
}
