package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.el2;

/* loaded from: classes9.dex */
public final class b8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ el2 f99615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99617f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(el2 el2Var, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2) {
        super(1);
        this.f99615d = el2Var;
        this.f99616e = c0Var;
        this.f99617f = c0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra ctrlInfo = (ra) obj;
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        boolean zContains = this.f99615d.getList(2).contains(ctrlInfo.field_tipsId);
        if (zContains) {
            this.f99616e.f292771d = true;
        } else {
            this.f99617f.f292771d = false;
        }
        return Boolean.valueOf(zContains);
    }
}
