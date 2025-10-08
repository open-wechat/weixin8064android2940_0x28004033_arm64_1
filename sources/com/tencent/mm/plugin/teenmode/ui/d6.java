package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.fq5;

/* loaded from: classes7.dex */
public final class d6 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163071d;

    public d6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        this.f163071d = teenModePrivatePwdUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str;
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163071d;
            com.tencent.mm.ui.widget.dialog.r3 r3Var = teenModePrivatePwdUI.f163004n;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (aVar.f9204c == 0) {
                m44.t1 t1Var = (m44.t1) bv4.n0.c(m44.t1.class);
                fq5 fq5Var = (fq5) aVar.f9207f;
                if (fq5Var == null || (str = fq5Var.f399301d) == null) {
                    str = ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h;
                }
                t1Var.f302564h = str;
                ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i = 2;
                Intent intent = new Intent(teenModePrivatePwdUI.getContext(), (Class<?>) SettingsTeenModeMain.class);
                intent.addFlags(67108864);
                intent.putExtra("intent_from_sys_to_inner", teenModePrivatePwdUI.f163005o);
                TeenModePrivatePwdUI teenModePrivatePwdUI2 = this.f163071d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(teenModePrivatePwdUI2, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$doModify$1$1", "emit", "(Lcom/tencent/mm/modelbase/flow/FlowEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                teenModePrivatePwdUI2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(teenModePrivatePwdUI2, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$doModify$1$1", "emit", "(Lcom/tencent/mm/modelbase/flow/FlowEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                u7.h(teenModePrivatePwdUI.getContext(), teenModePrivatePwdUI.getString(R.string.f46451w9));
                ((m44.t1) bv4.n0.c(m44.t1.class)).m(16);
            } else {
                Intent intent2 = new Intent();
                intent2.putExtra("result_err", aVar.f9205d);
                teenModePrivatePwdUI.setResult(0, intent2);
                teenModePrivatePwdUI.finish();
            }
        }
        return oh5.f0.f319900a;
    }
}
