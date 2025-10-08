package com.tencent.mm.feature.emoji;

import android.content.Context;
import wq4.zv4;

/* loaded from: classes.dex */
public final class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f62440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zv4 f62441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f62442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f62443g;

    public g3(Context context, int i16, int i17, zv4 zv4Var, String str, String str2) {
        this.f62440d = context;
        this.f62441e = zv4Var;
        this.f62442f = str;
        this.f62443g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f62440d, 1, false);
        i1Var.f198461i = new e3(1001, 1000);
        i1Var.f198469q = new f3(1001, this.f62441e, this.f62440d, 1000, this.f62442f, this.f62443g);
        i1Var.u();
    }
}
