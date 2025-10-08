package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f176111e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176112f;

    public i4(gj4.j jVar, ArrayList arrayList, gj4.y2 y2Var) {
        this.f176110d = jVar;
        this.f176111e = arrayList;
        this.f176112f = y2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj4.j jVar = this.f176110d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(jVar.f247396a, 1, false);
        ArrayList arrayList = this.f176111e;
        i1Var.f198461i = new f4(arrayList);
        gj4.y2 y2Var = this.f176112f;
        i1Var.f198469q = new g4(arrayList, jVar, y2Var);
        i1Var.A = new h4(jVar, y2Var);
        i1Var.u();
    }
}
