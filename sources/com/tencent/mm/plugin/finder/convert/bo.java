package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM;

/* loaded from: classes2.dex */
public final class bo implements hl2.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Cdo f97454a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97455b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gl.dd f97456c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f97457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f97458e;

    public bo(Cdo cdo, c75.s0 s0Var, gl.dd ddVar, int i16, boolean z16) {
        this.f97454a = cdo;
        this.f97455b = s0Var;
        this.f97456c = ddVar;
        this.f97457d = i16;
        this.f97458e = z16;
    }

    @Override // hl2.p
    public void a() {
        FinderMsgOperateVM.Companion companion = FinderMsgOperateVM.f116050f;
        gl.dd mention = this.f97456c;
        int iA = companion.a(mention);
        Cdo cdo = this.f97454a;
        cdo.getClass();
        c75.s0 holder = this.f97455b;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(mention, "mention");
        int i16 = this.f97457d;
        boolean z16 = this.f97458e;
        if (iA == 0) {
            cdo.r(holder, mention, i16, z16);
        } else {
            if (iA != 1) {
                return;
            }
            cdo.r(holder, mention, i16, z16);
        }
    }
}
