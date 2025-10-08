package com.tencent.wechat.aff.mm_foundation;

import a10.w;
import bv4.n0;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import iw1.e0;

/* loaded from: classes.dex */
class ZIDL_JhX8rYMLB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public d f202957a;

    public String ZIDL_A(String str) {
        ((w) this.f202957a).getClass();
        String strIa = ((oy1.e) ((e0) n0.c(e0.class))).Ia(str, "");
        return strIa == null ? "" : strIa;
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202957a = (d) obj;
    }
}
