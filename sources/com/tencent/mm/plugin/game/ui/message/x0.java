package com.tencent.mm.plugin.game.ui.message;

import android.database.Cursor;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes9.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Cursor f133203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f133204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f133205f;

    public x0(y0 y0Var, Cursor cursor, int i16) {
        this.f133205f = y0Var;
        this.f133203d = cursor;
        this.f133204e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f133205f;
        c1 c1Var = y0Var.f133209e;
        c1Var.W1 = new b1(c1Var, y0Var.f133208d, this.f133203d, this.f133204e);
        y0Var.f133209e.setLayoutManager(new LinearLayoutManager(y0Var.f133208d));
        c1 c1Var2 = y0Var.f133209e;
        c1Var2.setAdapter(c1Var2.W1);
    }
}
