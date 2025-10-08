package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes9.dex */
public final class z1 extends UIComponent implements q80.x0 {

    /* renamed from: d */
    public final xl3.o f149227d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149227d = new xl3.o(getLifecycleScope());
    }

    public void B3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtonePlayUIC", "onPauseRingtone", null);
        this.f149227d.D3();
    }

    public final void C3(cm3.i item, long j16, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtonePlayUIC", "on play ringtone " + item.n() + ",and id is " + j16 + " with action is play " + z16, null);
        this.f149227d.C3(item, j16, z16, z17, z18);
    }

    public final void D3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtonePlayUIC", "release", null);
        xl3.o oVar = this.f149227d;
        oVar.D3();
        ((g3) oVar.f424734g).i(new xl3.f(0L, null, 3));
        oVar.A3();
        kotlinx.coroutines.q2 q2Var = oVar.f424740p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        D3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        D3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        D3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        xl3.o oVar = this.f149227d;
        kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(oVar.f424731d, null, null, new xl3.n(oVar, null), 3, null);
        oVar.f424740p = q2VarD;
        ((kotlinx.coroutines.b3) q2VarD).c0();
    }
}
