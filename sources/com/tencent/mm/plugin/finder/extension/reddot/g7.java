package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.el2;

/* loaded from: classes9.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ el2 f99737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(el2 el2Var, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2) {
        super(1);
        this.f99737d = el2Var;
        this.f99738e = c0Var;
        this.f99739f = c0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra ctrlInfo = (ra) obj;
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        boolean zContains = this.f99737d.getList(2).contains(ctrlInfo.field_tipsId);
        if (zContains) {
            this.f99738e.f292771d = true;
        } else {
            this.f99739f.f292771d = false;
        }
        return Boolean.valueOf(zContains);
    }
}
