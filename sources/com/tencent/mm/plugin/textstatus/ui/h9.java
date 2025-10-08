package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class h9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164043d;

    public h9(TextStatusEditActivity textStatusEditActivity) {
        this.f164043d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i16;
        int i17;
        String str2;
        String str3;
        h9 h9Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        TextStatusEditActivity context = this.f164043d;
        AppCompatActivity context2 = context.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context2, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.C++;
        }
        if (context.f163666s1 == 1 || p64.i.a().I() || p64.i.a().F()) {
            context.getClass();
            String string = context.getString((p64.i.a().F() || p64.i.a().I()) ? R.string.itf : R.string.itg);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            context.F7(string);
            ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (p64.i.a().y() || p64.i.a().x()) {
            str = "android/view/View$OnClickListener";
            e64.h2 h2Var2 = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 8, e64.h2.class);
            if (h2Var2 != null) {
                i16 = (int) h2Var2.f219156y1;
                i17 = (int) h2Var2.f219158z1;
            } else {
                i16 = 0;
                i17 = 0;
            }
            l5 l5Var = TextStatusDoWhatActivityV2.f163595w1;
            int i18 = context.f163672v1;
            String str4 = context.V6().f219018g.f219268i;
            String str5 = context.V6().f219018g.f219264e;
            s44.d1 d1Var = context.f163664r1;
            kotlin.jvm.internal.o.g(context, "context");
            Intent intent = new Intent(context, (Class<?>) TextStatusDoWhatActivityV2.class);
            intent.putExtra("KEY_DEFAULT_BACKGROUND_ID", i18);
            intent.putExtra("KEY_CUSTOM_TITLE", str4);
            intent.putExtra("KEY_ICON_ID", str5);
            intent.putExtra("KEY_CLK_USER_DEFINE_ICON_COUNT", i16);
            intent.putExtra("KEY_CLK_ADD_ICON_TO_CUSTOM_TITLE_COUNT", i17);
            if (d1Var != null) {
                intent.putExtra("KEY_SET_STATUS_PARAM_FROM_EDIT", d1Var.toByteArray());
                intent.putExtra("KEY_SWITCH_ICON_BREATH_ANIM_PLAY_COUNT", d1Var.K);
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(3);
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            Object[] array2 = arrayList2.toArray();
            str2 = "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$12";
            str3 = "onClick";
            ie0.a.k(context, array2, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$Companion", "startForResultInEdit", "(Landroid/app/Activity;ILjava/lang/String;Ljava/lang/String;IILcom/tencent/mm/plugin/textstatus/api/SetStatusParam;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            context.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
            h9Var = this;
        } else {
            x4 x4Var = TextStatusDoWhatActivity.D;
            int i19 = context.f163672v1;
            String str6 = context.V6().f219018g.f219268i;
            kotlin.jvm.internal.o.g(context, "context");
            Intent intent2 = new Intent(context, (Class<?>) TextStatusDoWhatActivity.class);
            intent2.putExtra("KEY_DEFAULT_BACKGROUND_ID", i19);
            intent2.putExtra("KEY_CUSTOM_TITLE", str6);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(3);
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            str = "android/view/View$OnClickListener";
            ie0.a.k(context, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity$Companion", "startForResultInEdit", "(Landroid/app/Activity;ILjava/lang/String;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            context.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
            h9Var = this;
            str2 = "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$12";
            str3 = "onClick";
        }
        ie0.a.h(h9Var, str2, str, str3, "(Landroid/view/View;)V");
    }
}
