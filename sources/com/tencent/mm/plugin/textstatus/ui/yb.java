package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class yb extends vb {

    /* renamed from: b */
    public final String f164465b;

    /* renamed from: c */
    public final RefreshLoadMoreLayout f164466c;

    /* renamed from: d */
    public final com.tencent.mm.modelbase.u0 f164467d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f164468e;

    /* renamed from: f */
    public boolean f164469f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(String statusID, WxRecyclerAdapter adapter, RefreshLoadMoreLayout refreahLayout) {
        super(adapter);
        kotlin.jvm.internal.o.g(statusID, "statusID");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(refreahLayout, "refreahLayout");
        this.f164465b = statusID;
        this.f164466c = refreahLayout;
        xb xbVar = new xb(this, adapter);
        this.f164467d = xbVar;
        rg0.j1.d().a(6621, xbVar);
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    public boolean a() {
        return this.f164469f;
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    public void b() {
        rg0.j1.d().g(new t54.g(this.f164465b, this.f164468e));
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.vb
    public void c() {
        rg0.j1.d().s(6621, this.f164467d);
    }
}
