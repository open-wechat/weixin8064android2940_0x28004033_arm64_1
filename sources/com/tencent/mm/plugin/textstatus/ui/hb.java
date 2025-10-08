package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class hb extends eb {

    /* renamed from: a */
    public final String f164045a;

    /* renamed from: b */
    public final RefreshLoadMoreLayout f164046b;

    /* renamed from: c */
    public final com.tencent.mm.modelbase.u0 f164047c;

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f164048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(String statusID, WxRecyclerAdapter adapter, RefreshLoadMoreLayout refreshLoadMoreLayout, int i16, kotlin.jvm.internal.i iVar) {
        super(adapter);
        refreshLoadMoreLayout = (i16 & 4) != 0 ? null : refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(statusID, "statusID");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f164045a = statusID;
        this.f164046b = refreshLoadMoreLayout;
        gb gbVar = new gb(this, adapter);
        this.f164047c = gbVar;
        rg0.j1.d().a(6621, gbVar);
    }
}
