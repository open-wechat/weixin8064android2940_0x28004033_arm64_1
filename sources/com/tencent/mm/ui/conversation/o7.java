package com.tencent.mm.ui.conversation;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class o7 extends t7 {

    /* renamed from: b */
    public final /* synthetic */ q7 f195062b;

    public o7(q7 q7Var) {
        this.f195062b = q7Var;
    }

    @Override // com.tencent.mm.ui.conversation.t7
    public w7 a(Cursor cursor, int i16) {
        w7 w7Var = new w7();
        w7Var.f195273d = cursor.getLong(c(cursor, "lastMsgTime"));
        if ((cursor.getLong(c(cursor, "flag")) & 4611686018427387904L) != 0) {
            w7Var.f195274e = 1;
        } else {
            w7Var.f195274e = 0;
        }
        return w7Var;
    }

    @Override // com.tencent.mm.ui.conversation.t7
    public Cursor d() {
        return this.f195062b.f195149r.j();
    }
}
