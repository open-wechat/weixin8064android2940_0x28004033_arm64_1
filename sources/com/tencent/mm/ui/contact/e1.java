package com.tencent.mm.ui.contact;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContactCountView f193750d;

    public e1(ContactCountView contactCountView) {
        this.f193750d = contactCountView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContactCountView contactCountView = this.f193750d;
        if (!contactCountView.f193425f) {
            String[] strArr = nt0.b2.f314110p;
            if (contactCountView.f193428i == 1) {
                contactCountView.f193426g = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).O(strArr, nt0.w1.s(), "weixin", "helper_entry", "filehelper");
            } else {
                com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
                String[] strArr2 = {nt0.w1.s(), "weixin", "helper_entry", "filehelper"};
                com.tencent.mm.storage.o3 o3Var = (com.tencent.mm.storage.o3) h7VarR;
                o3Var.getClass();
                StringBuilder sb6 = new StringBuilder("select count(username) from rcontact where type & 1 !=0 and type & 32 =0 and type & 8 =0 and verifyFlag & 8 = 0");
                ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
                int i16 = 0;
                sb6.append(nt0.b2.c(gl.d4.COL_USERNAME, new String[]{"@chatroom", "@im.chatroom"}, new String[0]));
                if (strArr != null && strArr.length > 0) {
                    for (String str : strArr) {
                        sb6.append(" and rcontact.username != '");
                        sb6.append(str);
                        sb6.append("'");
                    }
                }
                for (int i17 = 0; i17 < 4; i17++) {
                    String str2 = strArr2[i17];
                    sb6.append(" and rcontact.username != '");
                    sb6.append(str2);
                    sb6.append("'");
                }
                Cursor cursorA = ((xu4.a0) o3Var.f183662d).a(sb6.toString(), null, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    i16 = cursorA.getInt(0);
                    cursorA.close();
                }
                contactCountView.f193426g = i16;
            }
        }
        int i18 = contactCountView.f193426g;
        contactCountView.post(new d1(this));
    }
}
