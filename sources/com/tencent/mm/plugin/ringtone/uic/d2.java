package com.tencent.mm.plugin.ringtone.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class d2 extends UIComponent implements q80.y0 {

    /* renamed from: d */
    public kotlinx.coroutines.q2 f149053d;

    /* renamed from: e */
    public final oh5.g f149054e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149054e = oh5.h.a(new c2(this));
    }

    public void B3() {
        kotlinx.coroutines.q2 q2Var = this.f149053d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        C3().e("");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        vl3.l lVar = ((g) d05.z.f207384a.a(activity).a(g.class)).f149074d;
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataViewModel", "clearDataSource", null);
        ((kotlinx.coroutines.flow.p2) lVar.f384340d).e(new q80.s0(null, 1));
    }

    public final yl3.u C3() {
        return (yl3.u) ((oh5.n) this.f149054e).getValue();
    }

    public void D3(boolean z16) {
        if (!C3().f437709g) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((g) d05.z.f207384a.a(activity).a(g.class)).B3();
            return;
        }
        if (z16) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            vl3.l lVar = ((g) d05.z.f207384a.a(activity2).a(g.class)).f149074d;
            lVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataViewModel", "loading", null);
            ((kotlinx.coroutines.flow.p2) lVar.f384340d).e(new q80.s0(null, 2));
        }
        kotlinx.coroutines.q2 q2Var = this.f149053d;
        boolean z17 = false;
        if (q2Var != null && q2Var.a()) {
            z17 = true;
        }
        if (z17) {
            return;
        }
        this.f149053d = kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new b2(this, null), 3, null);
    }

    public final String E3() {
        String string;
        yl3.s sVarA = yl3.s.f437697b.a(2, null);
        yl3.u uVar = sVarA instanceof yl3.u ? (yl3.u) sVarA : null;
        return (uVar == null || (string = Long.valueOf(uVar.f437708f).toString()) == null) ? "" : string;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneSearchDataUIC", "onCreateAfter", null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((v) d05.z.f207384a.a(activity).a(v.class)).getClass();
        yl3.u uVarC3 = C3();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        uVarC3.f437707e = ((b3) d05.z.f207384a.a(activity2).a(b3.class)).f149036e;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneSearchDataUIC", "onDestroy", null);
        yl3.u uVarC3 = C3();
        uVarC3.getClass();
        uVarC3.d(2, this);
        kotlinx.coroutines.q2 q2Var = this.f149053d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneSearchDataUIC", "onFinished", null);
        yl3.u uVarC3 = C3();
        uVarC3.getClass();
        uVarC3.d(2, this);
        kotlinx.coroutines.q2 q2Var = this.f149053d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        super.onFinished();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        kotlinx.coroutines.q2 q2Var = this.f149053d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        g gVar = (g) d05.z.f207384a.a(activity).a(g.class);
        List data = C3().f437700a;
        gVar.getClass();
        kotlin.jvm.internal.o.g(data, "data");
        if (!((ArrayList) data).isEmpty()) {
            gVar.C3(data);
        }
    }
}
