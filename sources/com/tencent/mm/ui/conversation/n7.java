package com.tencent.mm.ui.conversation;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class n7 extends t7 {

    /* renamed from: b */
    public final /* synthetic */ q7 f195001b;

    public n7(q7 q7Var) {
        this.f195001b = q7Var;
    }

    @Override // com.tencent.mm.ui.conversation.t7
    public w7 a(Cursor cursor, int i16) {
        w7 w7Var = new w7();
        String string = cursor.getString(c(cursor, gl.d4.COL_USERNAME));
        long j16 = cursor.getLong(c(cursor, "conversationTime"));
        w7Var.f195273d = j16;
        if (j16 == 0) {
            w7Var.f195273d = cursor.getLong(c(cursor, "flag")) & 72057594037927935L;
        }
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(string)) {
            w7Var.f195274e = 1;
        } else {
            w7Var.f195274e = 0;
        }
        return w7Var;
    }

    @Override // com.tencent.mm.ui.conversation.t7
    public Cursor d() {
        return this.f195001b.f195148q.j();
    }
}
