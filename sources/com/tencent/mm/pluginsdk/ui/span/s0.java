package com.tencent.mm.pluginsdk.ui.span;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.provider.ContactsContract;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import r53.i3;

/* loaded from: classes.dex */
public abstract class s0 {
    public static void a(Context context, String str) {
        Intent intent = new Intent("android.intent.action.INSERT_OR_EDIT", ContactsContract.Contacts.CONTENT_URI);
        intent.setType("vnd.android.cursor.item/person");
        intent.putExtra("phone", str);
        if (x8.I0(context, intent, false, false)) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper", "phoneModifyContact", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper", "phoneModifyContact", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e16) {
                m2.n("MicroMsg.MailPhoneMenuHelper", e16, "", new Object[0]);
            }
        }
    }

    public static boolean b() {
        Context context = a3.f181960a;
        Intent intent = new Intent("android.intent.action.INSERT");
        intent.setType("vnd.android.cursor.dir/contact");
        intent.putExtra("phone", "10086");
        return x8.I0(context, intent, false, false);
    }

    public static void c(Context context, String str, DialogInterface.OnDismissListener onDismissListener) throws NoSuchMethodException, SecurityException {
        boolean z16 = (w1.o() & 1) == 0;
        String strReplace = str.replace(" ", "").replace("#", "@");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        i1Var.q(context.getString(R.string.ii0, strReplace), 17, 0);
        i1Var.f198461i = new j0(z16, context);
        i1Var.f198469q = new k0(context, strReplace);
        i1Var.f198483x = new l0();
        i1Var.u();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(i1Var.f198459g.getWindow().getDecorView(), "email_actionsheet");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(i1Var.f198459g.getWindow().getDecorView(), 32, 28603);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lb(i1Var.f198459g.getWindow().getDecorView());
    }

    public static void d(Context context, String str, DialogInterface.OnDismissListener onDismissListener, Bundle bundle) throws NoSuchMethodException, SecurityException {
        if (!(context instanceof Activity)) {
            boolean z16 = x8.f182599a;
            m2.s("MicroMsg.MailPhoneMenuHelper", "context should be Activity, %s", new c4());
        }
        boolean zBooleanValue = rg0.j1.b().m() ? ((Boolean) rg0.j1.u().d().m(y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN, Boolean.FALSE)).booleanValue() : false;
        int i16 = bundle != null ? bundle.getInt("fromScene") : 0;
        String strReplace = str.replace(" ", "").replace("(", "").replace(")", "").replace("-", "");
        String strReplaceAll = strReplace.replaceAll("#", "%23");
        String string = bundle == null ? "" : bundle.getString("Contact_User");
        boolean z17 = x8.f182599a;
        String str2 = string != null ? string : "";
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str2, true);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        i1Var.q(context.getString(R.string.b54, strReplace), 17, 0);
        i1Var.f198461i = new o0(context, zBooleanValue, str2, d3VarN);
        i1Var.f198469q = new p0(context, strReplaceAll, strReplace, str, i16, bundle, onDismissListener);
        i1Var.f198453d = new q0(onDismissListener);
        i1Var.A = new r0(onDismissListener);
        i1Var.u();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(i1Var.f198459g.getWindow().getDecorView(), "phone_actionsheet");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(i1Var.f198459g.getWindow().getDecorView(), 32, 28603);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lb(i1Var.f198459g.getWindow().getDecorView());
    }
}
