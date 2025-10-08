package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class v5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallUserProfileUI f134569d;

    public v5(IPCallUserProfileUI iPCallUserProfileUI) {
        this.f134569d = iPCallUserProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallUserProfileUI iPCallUserProfileUI = this.f134569d;
        iPCallUserProfileUI.B.d();
        zy2.d dVar = iPCallUserProfileUI.B;
        dVar.f448204b = 1;
        dVar.f448205c = 5;
        dVar.b();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12766, 3);
        if (!x8.K0(iPCallUserProfileUI.f134260u)) {
            StringBuilder sb6 = new StringBuilder("smsto:");
            String str = iPCallUserProfileUI.f134260u;
            iPCallUserProfileUI.getClass();
            String str2 = "";
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((g70.f) jVar).getClass();
            String strSubstring = null;
            if (pp4.u.d(context, "android.permission.READ_CONTACTS", true)) {
                Cursor cursorQuery = com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=?", new String[]{str}, null);
                try {
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                while (!cursorQuery.isAfterLast()) {
                                    str2 = str2 + cursorQuery.getString(cursorQuery.getColumnIndex("data1")) + ",";
                                    cursorQuery.moveToNext();
                                }
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallUserProfileUI", "extractAddressItemFromCursor, error: %s, class: %s", e16.getMessage(), e16.getClass().getSimpleName());
                        }
                        cursorQuery.close();
                        strSubstring = str2.lastIndexOf(",") >= 0 ? str2.substring(0, str2.lastIndexOf(",")) : str2;
                    }
                } catch (Throwable th6) {
                    cursorQuery.close();
                    throw th6;
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallUserProfileUI", "no contact permission", null);
            }
            sb6.append(strSubstring);
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(sb6.toString()));
            intent.putExtra("sms_body", iPCallUserProfileUI.getString(R.string.g3v, nt0.w1.h().k2()));
            IPCallUserProfileUI iPCallUserProfileUI2 = this.f134569d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(iPCallUserProfileUI2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            iPCallUserProfileUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(iPCallUserProfileUI2, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (!x8.K0(iPCallUserProfileUI.f134261v)) {
            Intent intent2 = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + iPCallUserProfileUI.f134261v));
            intent2.putExtra("sms_body", iPCallUserProfileUI.getString(R.string.g3v, nt0.w1.h().k2()));
            IPCallUserProfileUI iPCallUserProfileUI3 = this.f134569d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.d(iPCallUserProfileUI3, arrayList3.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            iPCallUserProfileUI3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(iPCallUserProfileUI3, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
