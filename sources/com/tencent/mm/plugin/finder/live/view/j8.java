package com.tencent.mm.plugin.finder.live.view;

import java.util.List;

/* loaded from: classes.dex */
public final class j8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m8 f110051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(m8 m8Var) {
        super(1);
        this.f110051d = m8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        List list = this.f110051d.K;
        return Boolean.valueOf(list != null ? ph5.n0.M(list, str) : false);
    }
}
