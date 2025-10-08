package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import android.database.Cursor;

/* loaded from: classes7.dex */
public class yk implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f188391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk f188392e;

    public yk(zk zkVar, long j16) {
        this.f188392e = zkVar;
        this.f188391d = j16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s53.e0 e0VarV = nt0.n8.b().v();
        String str = ((com.tencent.mm.booter.notification.x) nt0.n8.f()).f60610b;
        long j16 = this.f188391d;
        if (((com.tencent.mm.storage.k8) e0VarV).v2(str, j16).getMsgId() > 0) {
            zk zkVar = this.f188392e;
            int iH0 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) zkVar.f188424a.f186947d.f315255c.a(hx4.w.class))).H0();
            int count = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) zkVar.f188424a.f186947d.f315255c.a(hx4.w.class))).getCount();
            s53.e0 e0VarV2 = nt0.n8.b().v();
            String str2 = ((com.tencent.mm.booter.notification.x) nt0.n8.f()).f60610b;
            com.tencent.mm.storage.k8 k8Var = (com.tencent.mm.storage.k8) e0VarV2;
            Cursor cursorA = k8Var.f183579r.a("SELECT * FROM " + k8Var.ya(str2) + " WHERE" + k8Var.Ba(str2) + "AND createTime < " + j16 + " ORDER BY createTime ASC LIMIT -1 OFFSET " + (iH0 - count), null, 0);
            int count2 = cursorA.getCount();
            cursorA.close();
            if (count2 >= 0 && count > count2) {
                zkVar.f188424a.f186947d.P(count2, false, false, 0);
            }
        }
    }
}
