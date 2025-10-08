package com.tencent.mm.pluginsdk.ui.span;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import r53.i3;
import tw4.h4;
import tw4.t4;
import wq4.cw4;
import wq4.dw4;
import wq4.rd4;

/* loaded from: classes.dex */
public class p0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f180805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f180806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f180807f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f180808g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f180809h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnDismissListener f180810i;

    public p0(Context context, String str, String str2, String str3, int i16, Bundle bundle, DialogInterface.OnDismissListener onDismissListener) {
        this.f180805d = context;
        this.f180806e = str;
        this.f180807f = str2;
        this.f180808g = str3;
        this.f180809h = bundle;
        this.f180810i = onDismissListener;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int itemId = menuItem.getItemId();
        DialogInterface.OnDismissListener onDismissListener = this.f180810i;
        if (itemId != 1) {
            String str = this.f180807f;
            Context context = this.f180805d;
            if (itemId == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12059, 0, 0, 0, 0, 0);
                Intent intent = new Intent();
                intent.putExtra("IPCallTalkUI_phoneNumber", str);
                oq4.l.j(context, "ipcall", ".ui.IPCallDialUI", intent, null);
            } else if (itemId == 3) {
                Activity activity = (Activity) context;
                Bundle bundle = this.f180809h;
                String string = bundle.getString("Contact_User");
                boolean z16 = x8.f182599a;
                String str2 = string != null ? string : "";
                d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str2, true);
                if (d3VarN == null) {
                    m2.e("MicroMsg.MailPhoneMenuHelper", "contact is null", null);
                } else {
                    String string2 = bundle.getString("Contact_Mobile_MD5");
                    String str3 = d3VarN.f248423x1;
                    boolean zK0 = x8.K0(string2);
                    String str4 = this.f180808g;
                    int i17 = (zK0 || string2 == str4 || d3VarN.s2()) ? 0 : 1;
                    ArrayList arrayList = new ArrayList();
                    if (!x8.K0(str3)) {
                        String[] strArrC = com.tencent.mm.contact.a.c(d3VarN, str3);
                        if (strArrC != null) {
                            for (String str5 : strArrC) {
                                arrayList.add(str5);
                            }
                        }
                        if (arrayList.contains(str4)) {
                            arrayList.remove(str4);
                        }
                    }
                    arrayList.add(str4);
                    if (arrayList.size() + i17 <= 5) {
                        rd4 rd4Var = new rd4();
                        rd4Var.f408975d = str2;
                        dw4 dw4Var = new dw4();
                        dw4Var.f397710e = new LinkedList();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str6 = (String) it.next();
                            if (ti1.e.c(str6)) {
                                cw4 cw4Var = new cw4();
                                cw4Var.f396837d = str6;
                                dw4Var.f397710e.add(cw4Var);
                                arrayList2.add(str6);
                            }
                        }
                        dw4Var.f397709d = arrayList2.size();
                        rd4Var.f408976e = dw4Var;
                        ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(60, rd4Var));
                        if (((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                            d3VarN.b3(com.tencent.mm.contact.a.a(arrayList));
                            com.tencent.mm.contact.a.d(d3VarN);
                            ((u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3VarN);
                        }
                        co.a.makeText(activity, activity.getString(R.string.jnm), 0).show();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12040, d3VarN.h1(), 4, Integer.valueOf(i17), Integer.valueOf(arrayList.size() + i17));
                    } else {
                        co.a.makeText(activity, activity.getString(R.string.f48378gz2), 0).show();
                    }
                }
            } else if (itemId == 4) {
                com.tencent.mm.sdk.platformtools.b0.d(context, str, str, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10115, "1");
                co.a.makeText(context, context.getString(R.string.f46332st), 1).show();
            } else if (itemId == 5) {
                String[] stringArray = (s0.b() && x8.I0(a3.f181960a, new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), false, false)) ? context.getResources().getStringArray(R.array.f34860a2) : s0.b() ? new String[]{context.getResources().getString(R.string.b4z)} : new String[]{context.getResources().getString(R.string.f46851b55)};
                context.getResources().getString(R.string.f46850b54);
                LayoutInflater.from(context);
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
                ArrayList arrayList3 = new ArrayList();
                new ArrayList();
                e0 e0Var = new e0(stringArray);
                f0 f0Var = new f0(context, str, onDismissListener);
                g0 g0Var = new g0(onDismissListener);
                i1Var.f198453d = g0Var;
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    h4 h4Var = (h4) ((MenuItem) it5.next());
                    h4Var.f367668x = null;
                    h4Var.f367669y = null;
                }
                arrayList3.clear();
                ArrayList arrayList4 = new ArrayList();
                int i18 = 0;
                while (true) {
                    String[] strArr = e0Var.f180736d;
                    if (i18 >= strArr.length) {
                        break;
                    }
                    String str7 = strArr[i18];
                    h4 h4Var2 = new h4(context, i18, 0);
                    h4Var2.f367656i = str7;
                    arrayList4.add(h4Var2);
                    i18++;
                }
                if (arrayList4.size() == 0) {
                    m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                } else {
                    i1Var.f198461i = e0Var;
                    i1Var.f198469q = f0Var;
                    i1Var.f198453d = g0Var;
                    i1Var.E = null;
                    i1Var.u();
                }
            }
        } else {
            Context context2 = this.f180805d;
            Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.f180806e));
            intent2.addFlags(268435456);
            boolean zI0 = x8.I0(context2, intent2, true, true);
            m2.j("MicroMsg.MailPhoneMenuHelper", "isIntentAvailable:%s", Boolean.valueOf(zI0));
            if (zI0) {
                try {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(intent2);
                    Collections.reverse(arrayList5);
                    ie0.a.d(context2, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper", "gotoPhoneCall", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context2.startActivity((Intent) arrayList5.get(0));
                    ie0.a.f(context2, "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper", "gotoPhoneCall", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e16) {
                    m2.n("MicroMsg.MailPhoneMenuHelper", e16, "", new Object[0]);
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10112, "1");
        }
        if (onDismissListener == null || menuItem.getItemId() == 5) {
            return;
        }
        onDismissListener.onDismiss(null);
    }
}
