package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class na implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164200d;

    public na(TextStatusEditActivity textStatusEditActivity) {
        this.f164200d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        e64.k2 k2Var;
        ArrayList<String> arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$visibilityClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7Var = TextStatusEditActivity.f163629p2;
        TextStatusEditActivity textStatusEditActivity = this.f164200d;
        Intent className = textStatusEditActivity.s7() ? new Intent().setClassName(textStatusEditActivity, "com.tencent.mm.plugin.textstatus.ui.TextStatusNewLabelUI") : new Intent().setClassName(textStatusEditActivity, "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        kotlin.jvm.internal.o.d(className);
        if (textStatusEditActivity.s7() && (arrayList = textStatusEditActivity.X1) != null) {
            className.putStringArrayListExtra("label_id", arrayList);
        }
        className.putExtra("KLabel_range_index", textStatusEditActivity.T1);
        className.putExtra("Klabel_name_list", textStatusEditActivity.U1);
        className.putExtra("Kother_user_name_list", textStatusEditActivity.V1);
        className.putExtra("Kchat_room_name_list", textStatusEditActivity.W1);
        className.putExtra("k_show_private", false);
        className.putExtra("k_show_include", false);
        textStatusEditActivity.getClass();
        className.putExtra("k_sns_label_ui_style", 0);
        if (textStatusEditActivity.T1 == 0 && (k2Var = (e64.k2) ((oh5.n) textStatusEditActivity.f163635b2).getValue()) != null) {
            className.putExtra("k_last_range_visible_state", k2Var.f219209d);
            className.putExtra("k_last_range_label_list", k2Var.f219211f);
            className.putExtra("k_last_range_user_list", k2Var.f219210e);
        }
        textStatusEditActivity.startActivityForResult(className, 4);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = textStatusEditActivity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.I++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$visibilityClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
