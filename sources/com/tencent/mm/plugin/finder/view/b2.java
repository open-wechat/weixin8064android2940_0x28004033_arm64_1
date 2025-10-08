package com.tencent.mm.plugin.finder.view;

import android.content.Context;

/* loaded from: classes.dex */
public final class b2 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f123847a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f123848b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f123849c;

    public b2(Context context, String str, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f123847a = context;
        this.f123848b = str;
        this.f123849c = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        e2.f124097a.a(this.f123847a, this.f123848b, "complete_copy_videoid", "view_clk");
        this.f123849c.z();
    }
}
