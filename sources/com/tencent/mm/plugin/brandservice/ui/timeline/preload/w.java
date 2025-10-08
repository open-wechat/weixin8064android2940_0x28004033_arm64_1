package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Bundle;
import wq4.yf5;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f89088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(com.tencent.mm.ipcinvoker.r rVar) {
        super(4);
        this.f89088d = rVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String errMsg = (String) obj3;
        yf5 resp = (yf5) obj4;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(resp, "resp");
        Bundle bundle = new Bundle();
        bundle.putInt("errType", iIntValue);
        bundle.putInt("errCode", iIntValue2);
        bundle.putString("errMsg", errMsg);
        bundle.putByteArray("resp", resp.toByteArray());
        this.f89088d.a(bundle);
        return oh5.f0.f319900a;
    }
}
