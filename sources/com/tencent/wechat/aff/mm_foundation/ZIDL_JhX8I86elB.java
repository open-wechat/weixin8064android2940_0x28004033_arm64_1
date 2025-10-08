package com.tencent.wechat.aff.mm_foundation;

import a10.a0;
import a10.y;
import a10.z;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import kotlinx.coroutines.l;

/* loaded from: classes.dex */
class ZIDL_JhX8I86elB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public e f202954a;

    public void ZIDL_A(long j16, String str) {
        l.d(((a0) this.f202954a).f350a, null, null, new z(j16, str, null), 3, null);
    }

    public void ZIDL_B(long j16, long j17, long j18) {
        l.d(((a0) this.f202954a).f350a, null, null, new y(j16, j17, j18, null), 3, null);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202954a = (e) obj;
    }
}
