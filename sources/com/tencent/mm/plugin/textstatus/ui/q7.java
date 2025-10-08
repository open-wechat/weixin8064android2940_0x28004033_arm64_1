package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164267d;

    public q7(TextStatusEditActivity textStatusEditActivity) {
        this.f164267d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$cameraClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TextStatusEditActivity textStatusEditActivity = this.f164267d;
        if (Math.abs(jCurrentTimeMillis - textStatusEditActivity.f163636c2) < 1000) {
            ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$cameraClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        textStatusEditActivity.f163636c2 = jCurrentTimeMillis;
        LayoutInflater.from(textStatusEditActivity);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) textStatusEditActivity, 1, false);
        tw4.g4 g4Var = new tw4.g4(textStatusEditActivity);
        new tw4.g4(textStatusEditActivity);
        o7 o7Var = new o7(textStatusEditActivity);
        p7 p7Var = new p7(textStatusEditActivity);
        g4Var.clear();
        tw4.g4 g4Var2 = new tw4.g4(textStatusEditActivity);
        o7Var.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = o7Var;
            i1Var.f198469q = p7Var;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = textStatusEditActivity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.E++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$cameraClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
