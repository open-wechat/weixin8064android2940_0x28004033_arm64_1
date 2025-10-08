package com.tencent.mm.ui.brandservice;

import android.database.Cursor;
import bu0.u2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import java.util.LinkedList;
import java.util.Map;
import nt0.n8;
import rg0.j1;
import wq4.fd5;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceNotifyUI f186434d;

    public j(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186434d = brandServiceNotifyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        int count;
        int i16;
        int i17;
        int i18;
        int i19 = BrandServiceNotifyUI.f186405y;
        BrandServiceNotifyUI brandServiceNotifyUI = this.f186434d;
        brandServiceNotifyUI.getClass();
        if (j1.a()) {
            System.currentTimeMillis();
            String str = "";
            StringBuilder sb6 = new StringBuilder("");
            Cursor cursorS = ((q3) n8.b().s()).s(1, null, brandServiceNotifyUI.f186411m, -1);
            if (cursorS != null) {
                int columnIndex = cursorS.getColumnIndex("unReadCount");
                int columnIndex2 = cursorS.getColumnIndex("conversationTime");
                int columnIndex3 = cursorS.getColumnIndex("flag");
                count = cursorS.getCount();
                p3 p3Var = new p3();
                j16 = 0;
                i16 = 0;
                i17 = 0;
                i18 = 0;
                while (cursorS.moveToNext()) {
                    String str2 = str;
                    p3Var.H1(cursorS.getLong(columnIndex3));
                    int i26 = cursorS.getInt(columnIndex);
                    if (i26 > 0) {
                        j16 = cursorS.getLong(columnIndex2);
                        i16++;
                        i17 += i26;
                    } else {
                        i26 = 0;
                    }
                    sb6.append(cursorS.isFirst() ? str2 : ".");
                    sb6.append(i26);
                    if (((q3) n8.b().s()).L(p3Var)) {
                        i18++;
                    }
                    str = str2;
                }
                cursorS.close();
            } else {
                j16 = 0;
                count = 0;
                i16 = 0;
                i17 = 0;
                i18 = 0;
            }
            g0.INSTANCE.c(13771, Integer.valueOf(count), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16 / 1000), Integer.valueOf(i18), sb6.toString());
            System.currentTimeMillis();
        }
        if (brandServiceNotifyUI.f186415q != 0) {
            g0.INSTANCE.c(13932, Integer.valueOf(((int) (System.currentTimeMillis() - brandServiceNotifyUI.f186415q)) / 1000), 2, Long.valueOf(brandServiceNotifyUI.f186418t), 0, Integer.valueOf(brandServiceNotifyUI.f186413o));
        }
        if (brandServiceNotifyUI.f186408g == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : brandServiceNotifyUI.f186408g.f186436J.entrySet()) {
            m mVar = (m) entry.getValue();
            fd5 fd5Var = new fd5();
            fd5Var.f398990d = (String) entry.getKey();
            fd5Var.f398991e = mVar.f398991e;
            fd5Var.f398992f = mVar.f398992f;
            fd5Var.f398996m = mVar.f398996m;
            fd5Var.f398994h = mVar.f186442p > 0;
            fd5Var.f398997n = mVar.f398997n;
            fd5Var.f398993g = mVar.f398993g;
            fd5Var.f398995i = mVar.f398995i;
            linkedList.add(fd5Var);
        }
        j1.n().f345592b.g(new u2(linkedList));
        linkedList.size();
    }
}
