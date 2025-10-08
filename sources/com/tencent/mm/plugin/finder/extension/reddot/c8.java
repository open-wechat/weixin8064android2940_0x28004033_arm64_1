package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.el2;

/* loaded from: classes9.dex */
public final class c8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ el2 f99635d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99636e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99637f;

    /* renamed from: g */
    public final /* synthetic */ e8 f99638g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(el2 el2Var, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, e8 e8Var) {
        super(1);
        this.f99635d = el2Var;
        this.f99636e = c0Var;
        this.f99637f = c0Var2;
        this.f99638g = e8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra ctrlInfo = (ra) obj;
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        boolean zContains = this.f99635d.getList(2).contains(ctrlInfo.field_tipsId);
        if (zContains) {
            this.f99637f.f292771d = true;
        } else {
            this.f99636e.f292771d = false;
        }
        if (zContains) {
            this.f99638g.f99674a.M(ctrlInfo.field_ctrInfo, "revokeRedDotPath#1");
        }
        return Boolean.valueOf(zContains);
    }
}
