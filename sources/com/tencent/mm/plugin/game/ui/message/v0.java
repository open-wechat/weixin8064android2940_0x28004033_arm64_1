package com.tencent.mm.plugin.game.ui.message;

import android.database.Cursor;

/* loaded from: classes9.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Cursor f133196d;

    /* renamed from: e */
    public final /* synthetic */ w0 f133197e;

    public v0(w0 w0Var, Cursor cursor) {
        this.f133197e = w0Var;
        this.f133196d = cursor;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar;
        w0 w0Var = this.f133197e;
        b1 b1Var = w0Var.f133199d.W1;
        Cursor cursor = this.f133196d;
        b1Var.v(cursor);
        w0Var.f133199d.W1.notifyDataSetChanged();
        if ((cursor == null || cursor.getCount() == 0) && (sVar = w0Var.f133199d.Z1) != null) {
            sVar.a();
        }
    }
}
