package com.tencent.mm.plugin.finder.feed;

import urgen.ur_54A4.UR_720C;

/* loaded from: classes2.dex */
public final class jk extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f101246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk(zk zkVar) {
        super(3);
        this.f101246d = zkVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n53.w wVar;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        bf2.a aVar = this.f101246d.f105436e;
        if (aVar != null && (wVar = aVar.f15055l) != null) {
            UR_720C.UR_0403(((n53.x) wVar).getCppPointer(), "CgiRelatedList", zBooleanValue, iIntValue2, iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
