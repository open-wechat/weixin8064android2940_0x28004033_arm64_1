package com.tencent.mm.ui.conversation;

import android.database.Cursor;
import java.util.LinkedList;
import java.util.Map;
import wq4.fd5;

/* loaded from: classes7.dex */
public class r8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f195185d;

    public r8(NewBizConversationUI newBizConversationUI) {
        this.f195185d = newBizConversationUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        int count;
        int i16;
        int i17;
        int i18;
        int i19 = NewBizConversationUI.f194451y;
        NewBizConversationUI newBizConversationUI = this.f195185d;
        newBizConversationUI.getClass();
        if (rg0.j1.a()) {
            System.currentTimeMillis();
            String str = "";
            StringBuilder sb6 = new StringBuilder("");
            Cursor cursorS = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).s(1, null, newBizConversationUI.f194457m, -1);
            if (cursorS != null) {
                int columnIndex = cursorS.getColumnIndex("unReadCount");
                int columnIndex2 = cursorS.getColumnIndex("conversationTime");
                int columnIndex3 = cursorS.getColumnIndex("flag");
                count = cursorS.getCount();
                com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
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
                    if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).L(p3Var)) {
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
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13771, Integer.valueOf(count), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16 / 1000), Integer.valueOf(i18), sb6.toString());
            System.currentTimeMillis();
        }
        if (newBizConversationUI.f194461q != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13932, Integer.valueOf(((int) (System.currentTimeMillis() - newBizConversationUI.f194461q)) / 1000), 2, Long.valueOf(newBizConversationUI.f194464t), 0, Integer.valueOf(newBizConversationUI.f194459o));
        }
        if (newBizConversationUI.f194454g == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : newBizConversationUI.f194454g.f195225J.entrySet()) {
            u8 u8Var = (u8) entry.getValue();
            fd5 fd5Var = new fd5();
            fd5Var.f398990d = (String) entry.getKey();
            fd5Var.f398991e = u8Var.f398991e;
            fd5Var.f398992f = u8Var.f398992f;
            fd5Var.f398996m = u8Var.f398996m;
            fd5Var.f398994h = u8Var.f195243p > 0;
            fd5Var.f398997n = u8Var.f398997n;
            fd5Var.f398993g = u8Var.f398993g;
            fd5Var.f398995i = u8Var.f398995i;
            linkedList.add(fd5Var);
        }
        rg0.j1.n().f345592b.g(new bu0.u2(linkedList));
        linkedList.size();
    }
}
