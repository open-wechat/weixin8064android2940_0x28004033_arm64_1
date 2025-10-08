package th1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f364491d;

    /* renamed from: e */
    public final /* synthetic */ v f364492e;

    /* renamed from: f */
    public final /* synthetic */ r3 f364493f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(v vVar, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f364492e = vVar;
        this.f364493f = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f364492e, this.f364493f, continuation);
        lVar.f364491d = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        boolean zB;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f364491d;
        r3 dialog = this.f364493f;
        kotlin.jvm.internal.o.f(dialog, "$dialog");
        ih1.c cVar = ih1.d.f270020i;
        v vVar = this.f364492e;
        com.tencent.wechat.aff.affroam.g gVar = vVar.f364543m;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        com.tencent.wechat.aff.affroam.u uVar = gVar.f202443g;
        kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
        ih1.d dVarA = cVar.a(uVar);
        AppCompatActivity context = vVar.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = true;
        if (dVarA.f270022b != ih1.g.f270036h) {
            zB = true;
        } else {
            ih1.d dVarE = kh1.v.f289500a.e(dVarA.f270021a);
            zB = ((dVarE == null || lh1.b.f298093a.h(dVarE)) ? lh1.g.f298105a : mh1.g.f304946a).b(context, dVarA);
        }
        if (!zB) {
            m2.j(d05.o.TAG, "Check permission failed.", null);
            d05.e.launchUI$default(vVar, null, null, new h(dialog, vVar, dVarA, null), 3, null);
            z16 = false;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            return f0Var;
        }
        kotlinx.coroutines.y0.g(x0Var);
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        com.tencent.wechat.aff.affroam.g gVar2 = vVar.f364543m;
        if (gVar2 == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        String str = gVar2.f202443g.f202604e;
        kotlin.jvm.internal.o.f(str, "getDeviceId(...)");
        boolean zM = q0Var.m(str);
        StringBuilder sb6 = new StringBuilder("Connectivity of Device=");
        com.tencent.wechat.aff.affroam.g gVar3 = vVar.f364543m;
        if (gVar3 == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        sb6.append(gVar3.f202443g.f202604e);
        sb6.append(" is ");
        sb6.append(zM);
        m2.j(d05.o.TAG, sb6.toString(), null);
        if (zM) {
            kotlinx.coroutines.l.d(x0Var, null, null, new k(vVar, dialog, null), 3, null);
        } else {
            d05.e.launchUI$default(vVar, null, null, new j(vVar, dialog, null), 3, null);
        }
        return f0Var;
    }
}
