package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class ma implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qa f112493a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f112494b;

    public ma(qa qaVar, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f112493a = qaVar;
        this.f112494b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        qa qaVar = this.f112493a;
        kotlinx.coroutines.l.d(qaVar.f112902b.f363005i, null, null, new la(this.f112494b, qaVar, null), 3, null);
    }
}
