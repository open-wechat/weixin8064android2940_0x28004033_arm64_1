package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.fq5;

/* loaded from: classes7.dex */
public final class p5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f163199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TeenModeGuardianInfoUI f163200e;

    public p5(com.tencent.mm.ui.widget.dialog.r3 r3Var, TeenModeGuardianInfoUI teenModeGuardianInfoUI) {
        this.f163199d = r3Var;
        this.f163200e = teenModeGuardianInfoUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str;
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            this.f163199d.dismiss();
            int i16 = aVar.f9204c;
            TeenModeGuardianInfoUI teenModeGuardianInfoUI = this.f163200e;
            if (i16 == 0) {
                u7.h(teenModeGuardianInfoUI.getContext(), teenModeGuardianInfoUI.getString(R.string.jtf));
                m44.t1 t1Var = (m44.t1) bv4.n0.c(m44.t1.class);
                fq5 fq5Var = (fq5) aVar.f9207f;
                if (fq5Var == null || (str = fq5Var.f399301d) == null) {
                    str = null;
                }
                t1Var.f302564h = str;
                ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i = 2;
                if (teenModeGuardianInfoUI.getIntent().getBooleanExtra("IntentKey_DontGoPwdUI", false)) {
                    teenModeGuardianInfoUI.setResult(-1);
                    teenModeGuardianInfoUI.finish();
                } else {
                    Intent intent = new Intent(teenModeGuardianInfoUI.getContext(), (Class<?>) TeenModePrivatePwdUI.class);
                    intent.putExtra("intent_process", 4);
                    intent.addFlags(67108864);
                    TeenModeGuardianInfoUI teenModeGuardianInfoUI2 = this.f163200e;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(teenModeGuardianInfoUI2, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModeGuardianInfoUI$doScene$1$1", "emit", "(Lcom/tencent/mm/modelbase/flow/FlowEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    teenModeGuardianInfoUI2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(teenModeGuardianInfoUI2, "com/tencent/mm/plugin/teenmode/ui/TeenModeGuardianInfoUI$doScene$1$1", "emit", "(Lcom/tencent/mm/modelbase/flow/FlowEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                ((m44.t1) bv4.n0.c(m44.t1.class)).m(14);
            } else {
                TeenModeGuardianInfoUI.Q6(teenModeGuardianInfoUI, aVar.f9205d);
                ((m44.t1) bv4.n0.c(m44.t1.class)).m(13);
            }
        }
        return oh5.f0.f319900a;
    }
}
