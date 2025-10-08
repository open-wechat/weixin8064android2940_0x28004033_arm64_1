package com.tencent.mm.plugin.finder.live.plugin;

import java.util.function.Consumer;

/* loaded from: classes3.dex */
public final class h50 implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ w50 f106816a;

    public h50(w50 w50Var) {
        this.f106816a = w50Var;
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        Integer num = (Integer) obj;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        w50 w50Var = this.f106816a;
        w50Var.getClass();
        ld2.u.e(w50Var, null, null, new v50(w50Var, iIntValue, null), 3, null);
    }
}
