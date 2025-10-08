package com.tencent.mm.plugin.finder.nearby.video;

import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.n7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f115233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(1);
        this.f115233d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Number) obj).intValue() == -1) {
            d0 d0Var = this.f115233d;
            return new n7(new z(d0Var), new a0(d0Var), null, false, 12, null);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.o("RecyclerViewAdapterEx", "type invalid", new Object[0]);
        return new l2();
    }
}
