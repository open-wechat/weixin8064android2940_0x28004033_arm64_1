package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class xq extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ br f105231a;

    /* renamed from: b */
    public final /* synthetic */ RefreshLoadMoreLayout f105232b;

    public xq(br brVar, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f105231a = brVar;
        this.f105232b = refreshLoadMoreLayout;
    }

    @Override // s65.o3
    public void b(int i16) {
        br brVar = this.f105231a;
        if (brVar.f100549p) {
            brVar.f100542f.c(true);
            return;
        }
        brVar.getClass();
        s65.q3 q3Var = new s65.q3(1);
        q3Var.f352594g = false;
        q3Var.f352593f = false;
        q3Var.f352595h = 0;
        this.f105232b.onPreFinishLoadMoreSmooth(q3Var);
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        br brVar = this.f105231a;
        if (brVar.f100549p) {
            return;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = brVar.f100545i;
        if (refreshLoadMoreLayout != null) {
            RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }
}
