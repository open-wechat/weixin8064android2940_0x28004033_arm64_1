package com.tencent.mm.ui.contact;

import android.database.Cursor;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class m3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p3 f194078d;

    public m3(p3 p3Var) {
        this.f194078d = p3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        bu0.x xVarKa = bu0.x2.Ka();
        xVarKa.getClass();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder();
        xVarKa.v2(sb6);
        xVarKa.e1(sb6);
        sb6.append(" and ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("type");
        sb6.append(" = ");
        sb6.append(2);
        sb6.append(" ");
        sb6.append(" order by ");
        sb6.append("rcontact.showHead asc,  case when length(rcontact.conRemarkPYFull) > 0 then upper(rcontact.conRemarkPYFull)  else upper(rcontact.quanPin) end asc,  case when length(rcontact.conRemark) > 0 then upper(rcontact.conRemark)  else upper(rcontact.quanPin) end asc,  upper(rcontact.quanPin) asc,  upper(rcontact.nickname) asc,  upper(rcontact.username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseFatherBizLst sql %s", string);
        Cursor cursorRawQuery = xVarKa.rawQuery(string, new String[0]);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorRawQuery.getString(0));
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        }
        p3 p3Var = this.f194078d;
        p3Var.f194144f = arrayList;
        p3Var.f194146h = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).Q();
        p3Var.post(new l3(this));
    }
}
