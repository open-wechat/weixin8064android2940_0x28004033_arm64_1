package oz2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.global.RepairerConfigNewSelectLabel;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import com.tencent.mm.ui.tools.q3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j5 {

    /* renamed from: a, reason: collision with root package name */
    public static final j5 f323348a = new j5();

    public final boolean a(Context context, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        if (x8.K0(str)) {
            String string = context.getString(R.string.g96);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            c(context, string);
            return false;
        }
        if (q3.d(36, str) > 0) {
            String string2 = context.getString(R.string.f45803cy);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(q3.b(18, ""))}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            c(context, str2);
            return false;
        }
        if (!(x8.K0(str) ? false : !x8.K0(kz2.r.aa().K1(str)))) {
            return true;
        }
        String string3 = context.getString(R.string.f45799cu);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        c(context, string3);
        return false;
    }

    public final boolean b() {
        return qy1.d.g().c(new RepairerConfigNewSelectLabel()) == 1;
    }

    public final void c(Context context, String text) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(text, "text");
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = text;
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
    }

    public final void d(Activity activity, String labelID, String labelName) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(labelID, "labelID");
        kotlin.jvm.internal.o.g(labelName, "labelName");
        if (b()) {
            Intent intent = new Intent(activity, (Class<?>) MvvmContactListUI.class);
            ArrayList arrayListO2 = kz2.r.aa().o2(labelID);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LabelHelper", "startLabelEditUIV2() called with: activity = " + activity + ", labelID = " + labelID + ", mLabelName = " + labelName + " size:" + (arrayListO2 != null ? arrayListO2.size() : 0), null);
            intent.putExtra("key_label_click_source", 2);
            intent.putExtra("list_type", 0);
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193829e, 256, 512));
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 7);
            intent.putExtra("menu_mode", 2);
            intent.putExtra("block_contact", x8.J1(com.tencent.mm.ui.contact.h5.c(), ","));
            intent.putExtra("always_select_contact", nt0.w1.s());
            intent.putExtra("need_show_multiSelect_bottom", true);
            intent.putExtra("label_id", labelID);
            intent.putExtra("label_name", labelName);
            intent.putExtra("key_confirm_menu_name", com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.mbg));
            intent.putExtra("key_confirm_menu_color", 1);
            intent.putExtra("need_show_expand_btn", true);
            intent.putExtra("INTENT_KEY_KEEP_ACTIVITY_WHEN_BACK_PRESSED", true);
            d05.j0.a(intent, c35.e1.class);
            d05.j0.a(intent, sz2.v0.class);
            d05.j0.a(intent, sz2.c2.class);
            d05.j0.a(intent, d35.d1.class);
            d05.j0.a(intent, sz2.u1.class);
            if (!x8.L0(arrayListO2)) {
                intent.putExtra("INTENT_KEY_SEARCH_LABEL_USERNAME_LIST", x8.c1(arrayListO2, ","));
            }
            d05.j0.a(intent, c35.l0.class);
            d05.j0.a(intent, d35.j4.class);
            d05.j0.a(intent, d35.s.class);
            d05.j0.a(intent, d35.f3.class);
            d05.j0.a(intent, d35.l3.class);
            d05.j0.a(intent, d35.w2.class);
            d05.j0.a(intent, d35.l2.class);
            d05.j0.a(intent, d35.a5.class);
            d05.j0.a(intent, sz2.n2.class);
            d05.j0.a(intent, sz2.d0.class);
            d05.j0.a(intent, d35.n.class);
            d05.j0.a(intent, d35.k.class);
            d05.j0.a(intent, d35.a0.class);
            d05.j0.a(intent, sz2.t2.class);
            d05.j0.a(intent, d35.n1.class);
            d05.j0.a(intent, d35.o.class);
            d05.j0.a(intent, c35.d0.class);
            d05.j0.a(intent, sz2.y1.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/LabelHelper", "startLabelEditUIV2", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/label/ui/LabelHelper", "startLabelEditUIV2", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
