package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Collections;
import wq4.eq5;
import wq4.fq5;
import wq4.xk6;
import wq4.yk6;

/* loaded from: classes7.dex */
public final class t6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163240d;

    public t6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        this.f163240d = teenModePrivatePwdUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws ClassNotFoundException {
        if (!(editable != null && editable.length() == 4)) {
            if (editable != null && editable.length() == 0) {
                return;
            }
            TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163240d;
            int i16 = TeenModePrivatePwdUI.f162998s;
            teenModePrivatePwdUI.a7();
            return;
        }
        TeenModePrivatePwdUI teenModePrivatePwdUI2 = this.f163240d;
        int i17 = TeenModePrivatePwdUI.f162998s;
        int iV6 = teenModePrivatePwdUI2.V6();
        kotlinx.coroutines.z0 z0Var = kotlinx.coroutines.z0.DEFAULT;
        zt0.c cVar = zt0.d.f447376a;
        if (iV6 == 1 || this.f163240d.V6() == 5) {
            TeenModePrivatePwdUI teenModePrivatePwdUI3 = this.f163240d;
            teenModePrivatePwdUI3.getClass();
            xk6 xk6Var = new xk6();
            xk6Var.f414437d = teenModePrivatePwdUI3.T6(teenModePrivatePwdUI3.b7());
            teenModePrivatePwdUI3.f163004n = tw4.e1.P(teenModePrivatePwdUI3, teenModePrivatePwdUI3.getString(R.string.f46545yv), teenModePrivatePwdUI3.getString(R.string.jtq), true, false, null);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 6895;
            lVar.f66576c = "/cgi-bin/micromsg-bin/verifyteenagermodepwd";
            lVar.f66574a = xk6Var;
            lVar.f66575b = new yk6();
            kotlinx.coroutines.flow.j jVarA = cVar.a(lVar.a());
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(teenModePrivatePwdUI3).a(mb3.b.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            LifecycleScope lifecycleScopeB3 = ((mb3.b) c1VarA).B3();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.c(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, z0Var, new j6(jVarA, teenModePrivatePwdUI3, null));
            return;
        }
        if (this.f163240d.V6() == 2) {
            if (this.f163240d.Y6()) {
                Intent intent = new Intent(this.f163240d.getContext(), (Class<?>) TeenModePrivatePwdUI.class);
                intent.putExtra(StateEvent.ActionValue.STAGE_PASS, this.f163240d.b7());
                intent.putExtra("intent_process", 2);
                intent.putExtra("intent_process_step_one", false);
                this.f163240d.startActivityForResult(intent, 100);
                return;
            }
            if (!this.f163240d.b7().equals(this.f163240d.getIntent().getStringExtra(StateEvent.ActionValue.STAGE_PASS))) {
                Intent intent2 = new Intent();
                intent2.putExtra("result_err", this.f163240d.getString(R.string.jto));
                this.f163240d.setResult(0, intent2);
                this.f163240d.finish();
                return;
            }
            TeenModePrivatePwdUI teenModePrivatePwdUI4 = this.f163240d;
            teenModePrivatePwdUI4.f163004n = tw4.e1.P(teenModePrivatePwdUI4, teenModePrivatePwdUI4.getString(R.string.f46545yv), teenModePrivatePwdUI4.getString(R.string.f46524yb), true, false, null);
            eq5 eq5Var = new eq5();
            eq5Var.f398402d = teenModePrivatePwdUI4.T6(teenModePrivatePwdUI4.b7());
            eq5Var.f398405g = 2;
            eq5Var.f398406h = ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h;
            eq5Var.f398407i = 2;
            com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
            lVar2.f66577d = 4277;
            lVar2.f66576c = "/cgi-bin/micromsg-bin/setteenagermodepwd";
            lVar2.f66574a = eq5Var;
            lVar2.f66575b = new fq5();
            kotlinx.coroutines.flow.j jVarA2 = cVar.a(lVar2.a());
            androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(teenModePrivatePwdUI4).a(mb3.b.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            LifecycleScope lifecycleScopeB32 = ((mb3.b) c1VarA2).B3();
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.c(lifecycleScopeB32, kotlinx.coroutines.internal.b0.f293133a, z0Var, new e6(jVarA2, teenModePrivatePwdUI4, null));
            return;
        }
        if (this.f163240d.V6() == 3) {
            if (this.f163240d.Y6()) {
                Intent intent3 = new Intent(this.f163240d.getContext(), (Class<?>) TeenModePrivatePwdUI.class);
                intent3.putExtra(StateEvent.ActionValue.STAGE_PASS, this.f163240d.b7());
                intent3.putExtra("intent_process", 3);
                intent3.putExtra("intent_process_step_one", false);
                this.f163240d.startActivityForResult(intent3, 100);
                return;
            }
            if (!this.f163240d.b7().equals(this.f163240d.getIntent().getStringExtra(StateEvent.ActionValue.STAGE_PASS))) {
                Intent intent4 = new Intent();
                intent4.putExtra("result_err", this.f163240d.getString(R.string.jto));
                this.f163240d.setResult(0, intent4);
                this.f163240d.finish();
                return;
            }
            if (nt0.b2.X()) {
                TeenModePrivatePwdUI teenModePrivatePwdUI5 = this.f163240d;
                teenModePrivatePwdUI5.f163004n = tw4.e1.P(teenModePrivatePwdUI5, teenModePrivatePwdUI5.getString(R.string.f46545yv), teenModePrivatePwdUI5.getString(R.string.f46524yb), true, false, null);
                eq5 eq5Var2 = new eq5();
                eq5Var2.f398402d = teenModePrivatePwdUI5.T6(teenModePrivatePwdUI5.b7());
                eq5Var2.f398405g = 1;
                com.tencent.mm.modelbase.l lVar3 = new com.tencent.mm.modelbase.l();
                lVar3.f66577d = 4277;
                lVar3.f66576c = "/cgi-bin/micromsg-bin/setteenagermodepwd";
                lVar3.f66574a = eq5Var2;
                lVar3.f66575b = new fq5();
                kotlinx.coroutines.flow.j jVarA3 = cVar.a(lVar3.a());
                androidx.lifecycle.c1 c1VarA3 = d05.z.f207384a.a(teenModePrivatePwdUI5).a(mb3.b.class);
                kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
                LifecycleScope lifecycleScopeB33 = ((mb3.b) c1VarA3).B3();
                kotlinx.coroutines.o0 o0Var3 = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.l.c(lifecycleScopeB33, kotlinx.coroutines.internal.b0.f293133a, z0Var, new c6(jVarA3, teenModePrivatePwdUI5, null));
                return;
            }
            if (this.f163240d.Z6()) {
                Intent intent5 = new Intent();
                intent5.putExtra(StateEvent.ActionValue.STAGE_PASS, this.f163240d.b7());
                intent5.putExtra("IntentResult_GoTeenModeGuardianInfoUI", true);
                this.f163240d.setResult(0);
            } else {
                Intent intent6 = new Intent(this.f163240d.getContext(), (Class<?>) TeenModeGuardianInfoUI.class);
                intent6.putExtra(StateEvent.ActionValue.STAGE_PASS, this.f163240d.b7());
                TeenModePrivatePwdUI teenModePrivatePwdUI6 = this.f163240d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent6);
                Collections.reverse(arrayList);
                ie0.a.d(teenModePrivatePwdUI6, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$onCreate$6", "afterTextChanged", "(Landroid/text/Editable;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                teenModePrivatePwdUI6.startActivity((Intent) arrayList.get(0));
                ie0.a.f(teenModePrivatePwdUI6, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$onCreate$6", "afterTextChanged", "(Landroid/text/Editable;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            s6 s6Var = new s6(this.f163240d);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(s6Var, 200L, false);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
