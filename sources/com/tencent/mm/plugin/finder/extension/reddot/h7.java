package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.el2;

/* loaded from: classes9.dex */
public final class h7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ el2 f99754d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99755e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99756f;

    /* renamed from: g */
    public final /* synthetic */ k7 f99757g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(el2 el2Var, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, k7 k7Var) {
        super(1);
        this.f99754d = el2Var;
        this.f99755e = c0Var;
        this.f99756f = c0Var2;
        this.f99757g = k7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra ctrlInfo = (ra) obj;
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        boolean zContains = this.f99754d.getList(2).contains(ctrlInfo.field_tipsId);
        if (zContains) {
            this.f99756f.f292771d = true;
        } else {
            this.f99755e.f292771d = false;
        }
        if (zContains) {
            this.f99757g.M(ctrlInfo.field_ctrInfo, "revokeRedDotPath#1");
        }
        return Boolean.valueOf(zContains);
    }
}
