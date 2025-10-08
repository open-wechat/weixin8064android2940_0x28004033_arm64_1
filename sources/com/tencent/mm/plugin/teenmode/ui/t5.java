package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.widget.MMClearEditText;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.nio.charset.Charset;
import java.util.ArrayList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import wq4.eq5;
import wq4.fq5;

/* loaded from: classes7.dex */
public final class t5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TeenModeGuardianInfoUI f163239d;

    public t5(TeenModeGuardianInfoUI teenModeGuardianInfoUI) {
        this.f163239d = teenModeGuardianInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte[] bArrDoFinal;
        byte[] bArrDoFinal2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/TeenModeGuardianInfoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TeenModeGuardianInfoUI.f162995h;
        TeenModeGuardianInfoUI teenModeGuardianInfoUI = this.f163239d;
        teenModeGuardianInfoUI.getClass();
        eq5 eq5Var = new eq5();
        eq5Var.f398405g = 1;
        String stringExtra = teenModeGuardianInfoUI.getIntent().getStringExtra(StateEvent.ActionValue.STAGE_PASS);
        if (stringExtra == null) {
            stringExtra = "";
        }
        Charset charset = wk5.c.f393260a;
        byte[] bytes = stringExtra.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strJ = rg0.j1.b().j();
        kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
        byte[] bytes2 = strJ.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
            bArrDoFinal = mac.doFinal(bytes2);
            kotlin.jvm.internal.o.f(bArrDoFinal, "doFinal(...)");
        } catch (Throwable unused) {
            bArrDoFinal = new byte[0];
        }
        String strJ2 = rg0.j1.b().j();
        kotlin.jvm.internal.o.f(strJ2, "getUinString(...)");
        byte[] bytes3 = strJ2.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
        try {
            Mac mac2 = Mac.getInstance("HmacSHA256");
            mac2.init(new SecretKeySpec(bArrDoFinal, "HmacSHA256"));
            bArrDoFinal2 = mac2.doFinal(bytes3);
            kotlin.jvm.internal.o.f(bArrDoFinal2, "doFinal(...)");
        } catch (Throwable unused2) {
            bArrDoFinal2 = new byte[0];
        }
        eq5Var.f398402d = new com.tencent.mm.protobuf.g(bArrDoFinal2, 0, bArrDoFinal2.length);
        eq5Var.f398403e = ((MMClearEditText) ((oh5.n) teenModeGuardianInfoUI.f162996f).getValue()).getText().toString();
        eq5Var.f398404f = ((MMClearEditText) ((oh5.n) teenModeGuardianInfoUI.f162997g).getValue()).getText().toString();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4277;
        lVar.f66576c = "/cgi-bin/micromsg-bin/setteenagermodepwd";
        lVar.f66574a = eq5Var;
        lVar.f66575b = new fq5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(teenModeGuardianInfoUI.getContext(), "", teenModeGuardianInfoUI.getString(R.string.yb), true, false, null);
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(oVarA);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(teenModeGuardianInfoUI).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        LifecycleScope lifecycleScopeB3 = ((mb3.b) c1VarA).B3();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.c(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, kotlinx.coroutines.z0.DEFAULT, new q5(jVarA, r3VarP, teenModeGuardianInfoUI, null));
        teenModeGuardianInfoUI.hideVKB();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/TeenModeGuardianInfoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
