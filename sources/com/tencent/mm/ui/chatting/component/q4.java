package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import java.util.List;

/* loaded from: classes7.dex */
public class q4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f187985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l4 f187986e;

    public q4(l4 l4Var, List list) {
        this.f187986e = l4Var;
        this.f187985d = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "MENU_ID_SEND_NORMAL to MENU_ID_SEND_RECORD", null);
        List list = this.f187985d;
        l4 l4Var = this.f187986e;
        e5 e5Var = l4Var.f187712d;
        e5Var.f187310m = false;
        cp3.g.a().f205236a.f56435e = 1L;
        if (com.tencent.mm.ui.chatting.t3.c(e5Var.f186947d.g(), list, e5Var.f187309i, e5Var.f187308h.h1(), 3, l4Var.f187712d, ((a1) ((hx4.m) e5Var.f186947d.f315255c.a(hx4.m.class))).A, ((a1) ((hx4.m) e5Var.f186947d.f315255c.a(hx4.m.class))).B, 1, false)) {
            return;
        }
        cp3.g.a().b();
    }
}
