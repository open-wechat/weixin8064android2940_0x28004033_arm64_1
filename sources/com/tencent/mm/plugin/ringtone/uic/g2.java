package com.tencent.mm.plugin.ringtone.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class g2 extends UIComponent {

    /* renamed from: d */
    public kotlinx.coroutines.q2 f149079d;

    /* renamed from: e */
    public boolean f149080e;

    /* renamed from: f */
    public final oh5.g f149081f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149080e = true;
        this.f149081f = oh5.h.a(new f2(this));
    }

    public final yl3.z B3() {
        return (yl3.z) ((oh5.n) this.f149081f).getValue();
    }

    public final void C3(boolean z16, cm3.i iVar, boolean z17) {
        kotlinx.coroutines.q2 q2Var;
        if (!z16 && !B3().f437731g) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((g) d05.z.f207384a.a(activity).a(g.class)).B3();
            return;
        }
        if (z17 && (q2Var = this.f149079d) != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.f149079d;
        if (q2Var2 != null && q2Var2.a()) {
            return;
        }
        this.f149079d = kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new e2(this, z16, iVar, null), 3, null);
    }

    public final String D3() {
        String string;
        yl3.s sVarA = yl3.s.f437697b.a(1, null);
        yl3.z zVar = sVarA instanceof yl3.z ? (yl3.z) sVarA : null;
        return (zVar == null || (string = Long.valueOf(zVar.f437730f).toString()) == null) ? "" : string;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneSelectDataUIC", "onCreateAfter", null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((v) d05.z.f207384a.a(activity).a(v.class)).getClass();
        yl3.z zVarB3 = B3();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        zVarB3.f437729e = ((b3) d05.z.f207384a.a(activity2).a(b3.class)).f149036e;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneSelectDataUIC", "onDestroy", null);
        yl3.z zVarB3 = B3();
        zVarB3.getClass();
        zVarB3.d(1, this);
        kotlinx.coroutines.q2 q2Var = this.f149079d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneSelectDataUIC", "onFinished", null);
        yl3.z zVarB3 = B3();
        zVarB3.getClass();
        zVarB3.d(1, this);
        kotlinx.coroutines.q2 q2Var = this.f149079d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        super.onFinished();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        kotlinx.coroutines.q2 q2Var = this.f149079d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
