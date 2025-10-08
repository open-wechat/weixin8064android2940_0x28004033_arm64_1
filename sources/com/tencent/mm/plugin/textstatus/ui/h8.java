package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164042d;

    public h8(TextStatusEditActivity textStatusEditActivity) {
        this.f164042d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$initBlur$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusEditActivity textStatusEditActivity = this.f164042d;
        if (textStatusEditActivity.U6().f164110d == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$initBlur$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = textStatusEditActivity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            if (n54.e.a(textStatusEditActivity.V6())) {
                h2Var.L++;
            } else {
                h2Var.K++;
            }
        }
        e64.b0 b0VarV6 = textStatusEditActivity.V6();
        b0VarV6.f219029u = 1 ^ b0VarV6.f219029u;
        textStatusEditActivity.H7();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$initBlur$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
