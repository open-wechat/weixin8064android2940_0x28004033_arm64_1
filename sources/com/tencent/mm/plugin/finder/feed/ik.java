package com.tencent.mm.plugin.finder.feed;

import urgen.ur_54A4.UR_720C;

/* loaded from: classes2.dex */
public final class ik extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f101139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik(zk zkVar) {
        super(1);
        this.f101139d = zkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n53.w wVar;
        int iIntValue = ((Number) obj).intValue();
        bf2.a aVar = this.f101139d.f105436e;
        if (aVar != null && (wVar = aVar.f15055l) != null) {
            UR_720C.UR_EA00(((n53.x) wVar).getCppPointer(), "CgiRelatedList", iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
