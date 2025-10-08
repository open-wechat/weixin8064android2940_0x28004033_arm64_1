package com.tencent.mm.ui.chatting.component.biz;

import android.database.Cursor;
import bu0.x2;
import com.tencent.mm.autogen.mmdata.rpt.ServiceAcctMuteOpStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import nt0.b2;
import nt0.kc;
import nt0.w1;
import r53.i3;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f187125d;

    public t(v vVar) {
        this.f187125d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1.S(true);
        bu0.x xVarKa = x2.Ka();
        xVarKa.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = xVarKa.rawQuery(String.format(Locale.US, "select %s from %s where %s = %d", d4.COL_USERNAME, "bizinfo", "type", 1), new String[0]);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorRawQuery.getString(0));
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!b2.d(str)) {
                this.f187125d.f187128b.f187130e.add(str);
            }
        }
        long jG1 = 0;
        for (String str2 : this.f187125d.f187128b.f187130e) {
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str2, true);
            b2.m0(d3VarN, false);
            p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(str2);
            if (p3VarP != null) {
                ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, str2);
                if (!b2.N(d3VarN)) {
                    jG1 += p3VarP.g1();
                }
            }
        }
        ((t0) t0.f344539d).B(new s(this));
        ServiceAcctMuteOpStruct serviceAcctMuteOpStruct = new ServiceAcctMuteOpStruct();
        serviceAcctMuteOpStruct.f57313d = 2L;
        serviceAcctMuteOpStruct.f57314e = kc.a();
        serviceAcctMuteOpStruct.f57315f = jG1;
        serviceAcctMuteOpStruct.k();
    }
}
