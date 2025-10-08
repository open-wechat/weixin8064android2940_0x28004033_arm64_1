package com.tencent.mm.plugin.shake.ui;

import android.content.DialogInterface;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.n8;

/* loaded from: classes9.dex */
public class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z0 f152599d;

    public x0(z0 z0Var) {
        this.f152599d = z0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[2];
        objArr[0] = 2;
        jq3.i0 i0VarYa = eq3.h0.ya();
        i0VarYa.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorJ = i0VarYa.f282264d.j("SELECT * FROM shaketvhistory ORDER BY createtime DESC", null);
        if (cursorJ != null) {
            while (cursorJ.moveToNext()) {
                jq3.h0 h0Var = new jq3.h0();
                h0Var.convertFrom(cursorJ);
                arrayList.add(h0Var);
            }
            cursorJ.close();
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb6.append(((jq3.h0) it.next()).field_username);
            sb6.append("|");
        }
        objArr[1] = sb6.toString();
        g0Var.c(12662, objArr);
        eq3.h0.ya().f282264d.delete("shaketvhistory", null, null);
        n8.e().g(new jq3.h(2, null));
        z0 z0Var = this.f152599d;
        z0Var.f152608d.f152467e.q();
        z0Var.f152608d.enableOptionMenu(false);
    }
}
