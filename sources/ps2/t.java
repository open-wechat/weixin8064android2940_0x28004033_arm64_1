package ps2;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import mh4.l2;
import nt0.kc;
import wq4.it4;
import wq4.jt4;

/* loaded from: classes9.dex */
public final class t extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f330555d;

    /* renamed from: e, reason: collision with root package name */
    public long f330556e;

    /* renamed from: f, reason: collision with root package name */
    public final long f330557f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.modelbase.i f330558g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f330555d = "MicroMsg.FTS.FTSPardusUIC";
        this.f330557f = 60L;
    }

    public static final void I3(t tVar) {
        tVar.getClass();
        if (System.currentTimeMillis() - tVar.f330556e <= tVar.f330557f * 1000 || l2.l()) {
            return;
        }
        com.tencent.mm.modelbase.i iVar = tVar.f330558g;
        if (iVar != null) {
            iVar.e();
        }
        it4 it4Var = new it4();
        it4Var.f401863d = l2.i();
        it4Var.f401864e = l2.g();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1417;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/parduspresearch";
        lVar.f66574a = it4Var;
        lVar.f66575b = new jt4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar2 = new com.tencent.mm.modelbase.i();
        iVar2.k(oVarA);
        tVar.f330558g = iVar2;
        ma5.g gVarJ = iVar2.j();
        if (gVarJ != null) {
            LayoutInflater.Factory activity = tVar.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.vending.lifecycle.ILifeCycleKeeper<*>");
            gVarJ.m((c65.b) activity);
            gVarJ.i(new s(tVar));
        }
        tVar.f330556e = kc.c();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.o0(getActivity(), new r(this));
        }
    }
}
